"""
Graph Coverage Module
Week 2: Graph Coverage Criteria

This module implements graph representations and coverage algorithms
for software testing.
"""

from typing import List, Set, Dict, Tuple
from collections import defaultdict, deque


class Graph:
    """
    Represents a directed graph for control flow analysis.
    
    Nodes represent program statements or basic blocks.
    Edges represent control flow between nodes.
    """
    
    def __init__(self):
        """Initialize an empty graph."""
        self.adjacency_list: Dict[int, List[int]] = defaultdict(list)
        self.nodes: Set[int] = set()
        self.edges: Set[Tuple[int, int]] = set()
        
    def add_node(self, node: int):
        """Add a node to the graph."""
        self.nodes.add(node)
        
    def add_edge(self, from_node: int, to_node: int):
        """Add a directed edge from from_node to to_node."""
        self.nodes.add(from_node)
        self.nodes.add(to_node)
        self.adjacency_list[from_node].append(to_node)
        self.edges.add((from_node, to_node))
        
    def get_successors(self, node: int) -> List[int]:
        """Get all nodes directly reachable from given node."""
        return self.adjacency_list[node]
    
    def get_predecessors(self, node: int) -> List[int]:
        """Get all nodes that directly reach the given node."""
        predecessors = []
        for n in self.nodes:
            if node in self.adjacency_list[n]:
                predecessors.append(n)
        return predecessors
    
    def __str__(self):
        """String representation of the graph."""
        result = "Graph:\n"
        result += f"Nodes: {sorted(self.nodes)}\n"
        result += "Edges:\n"
        for node in sorted(self.nodes):
            if self.adjacency_list[node]:
                for successor in self.adjacency_list[node]:
                    result += f"  {node} -> {successor}\n"
        return result


class CoverageAnalyzer:
    """Analyzes coverage criteria for graphs."""
    
    def __init__(self, graph: Graph):
        """Initialize analyzer with a graph."""
        self.graph = graph
        
    def node_coverage_requirements(self) -> Set[int]:
        """
        Calculate node coverage requirements.
        Returns set of all nodes that must be visited.
        """
        return self.graph.nodes.copy()
    
    def edge_coverage_requirements(self) -> Set[Tuple[int, int]]:
        """
        Calculate edge coverage requirements.
        Returns set of all edges that must be traversed.
        """
        return self.graph.edges.copy()
    
    def edge_pair_coverage_requirements(self) -> Set[Tuple[int, int, int]]:
        """
        Calculate edge-pair coverage requirements.
        Returns set of all adjacent edge pairs.
        """
        edge_pairs = set()
        for node in self.graph.nodes:
            successors = self.graph.get_successors(node)
            for succ in successors:
                next_successors = self.graph.get_successors(succ)
                for next_succ in next_successors:
                    edge_pairs.add((node, succ, next_succ))
        return edge_pairs
    
    def find_all_paths(self, start: int, end: int, max_length: int = 10) -> List[List[int]]:
        """
        Find all simple paths from start to end.
        Limited to max_length to avoid infinite loops.
        
        A simple path has no repeated nodes (except possibly start==end).
        """
        def dfs(current: int, target: int, path: List[int], visited: Set[int], all_paths: List[List[int]]):
            if len(path) > max_length:
                return
            
            if current == target and len(path) > 1:
                all_paths.append(path.copy())
                return
            
            visited.add(current)
            
            for neighbor in self.graph.get_successors(current):
                if neighbor not in visited:
                    path.append(neighbor)
                    dfs(neighbor, target, path, visited, all_paths)
                    path.pop()
            
            visited.remove(current)
        
        all_paths = []
        dfs(start, end, [start], set(), all_paths)
        return all_paths
    
    def calculate_node_coverage(self, test_paths: List[List[int]]) -> float:
        """
        Calculate percentage of nodes covered by test paths.
        
        Args:
            test_paths: List of paths, where each path is a list of nodes
            
        Returns:
            Coverage percentage (0.0 to 100.0)
        """
        if not self.graph.nodes:
            return 100.0
        
        covered_nodes = set()
        for path in test_paths:
            covered_nodes.update(path)
        
        coverage = (len(covered_nodes) / len(self.graph.nodes)) * 100
        return coverage
    
    def calculate_edge_coverage(self, test_paths: List[List[int]]) -> float:
        """
        Calculate percentage of edges covered by test paths.
        
        Args:
            test_paths: List of paths, where each path is a list of nodes
            
        Returns:
            Coverage percentage (0.0 to 100.0)
        """
        if not self.graph.edges:
            return 100.0
        
        covered_edges = set()
        for path in test_paths:
            for i in range(len(path) - 1):
                covered_edges.add((path[i], path[i + 1]))
        
        coverage = (len(covered_edges) / len(self.graph.edges)) * 100
        return coverage
    
    def get_uncovered_nodes(self, test_paths: List[List[int]]) -> Set[int]:
        """Return nodes not covered by test paths."""
        covered_nodes = set()
        for path in test_paths:
            covered_nodes.update(path)
        return self.graph.nodes - covered_nodes
    
    def get_uncovered_edges(self, test_paths: List[List[int]]) -> Set[Tuple[int, int]]:
        """Return edges not covered by test paths."""
        covered_edges = set()
        for path in test_paths:
            for i in range(len(path) - 1):
                covered_edges.add((path[i], path[i + 1]))
        return self.graph.edges - covered_edges


def create_simple_if_graph() -> Graph:
    """
    Create a simple if-else graph:
    
        1 (Start)
        |
        2 (Condition)
       / \
      3   4
       \ /
        5 (End)
    """
    graph = Graph()
    graph.add_edge(1, 2)
    graph.add_edge(2, 3)
    graph.add_edge(2, 4)
    graph.add_edge(3, 5)
    graph.add_edge(4, 5)
    return graph


def create_loop_graph() -> Graph:
    """
    Create a graph with a loop:
    
        1 (Start)
        |
        2 (Loop condition)
       / \
      3   5 (Exit)
      |   
      4   
      |   
      └→ 2 (Back)
    """
    graph = Graph()
    graph.add_edge(1, 2)
    graph.add_edge(2, 3)  # Enter loop
    graph.add_edge(3, 4)
    graph.add_edge(4, 2)  # Back edge
    graph.add_edge(2, 5)  # Exit loop
    return graph


if __name__ == "__main__":
    print("=" * 50)
    print("Graph Coverage Examples")
    print("=" * 50)
    
    # Example 1: Simple if-else
    print("\n1. Simple If-Else Graph:")
    graph1 = create_simple_if_graph()
    print(graph1)
    
    analyzer1 = CoverageAnalyzer(graph1)
    print(f"Node Coverage Requirements: {analyzer1.node_coverage_requirements()}")
    print(f"Edge Coverage Requirements: {analyzer1.edge_coverage_requirements()}")
    print(f"Edge-Pair Requirements: {analyzer1.edge_pair_coverage_requirements ()}")
    
    # Test paths for graph1
    test_paths_1 = [
        [1, 2, 3, 5],  # True branch
        [1, 2, 4, 5]   # False branch
    ]
    print(f"\nTest Paths: {test_paths_1}")
    print(f"Node Coverage: {analyzer1.calculate_node_coverage(test_paths_1):.1f}%")
    print(f"Edge Coverage: {analyzer1.calculate_edge_coverage(test_paths_1):.1f}%")
    
    # Example 2: Loop graph
    print("\n\n2. Loop Graph:")
    graph2 = create_loop_graph()
    print(graph2)
    
    analyzer2 = CoverageAnalyzer(graph2)
    
    # Different test paths exploring loop
    test_paths_2 = [
        [1, 2, 5],              # Skip loop
        [1, 2, 3, 4, 2, 5],     # Loop once
    ]
    print(f"Test Paths: {test_paths_2}")
    print(f"Node Coverage: {analyzer2.calculate_node_coverage(test_paths_2):.1f}%")
    print(f"Edge Coverage: {analyzer2.calculate_edge_coverage(test_paths_2):.1f}%")
    
    uncovered = analyzer2.get_uncovered_edges(test_paths_2)
    if uncovered:
        print(f"Uncovered Edges: {uncovered}")
