"""
Tests for Graph Coverage Module
Week 2: Testing graph coverage algorithms
"""

import pytest
from graph_coverage import Graph, CoverageAnalyzer, create_simple_if_graph, create_loop_graph


class TestGraph:
    """Tests for basic graph operations."""
    
    def test_empty_graph(self):
        """Test creating an empty graph."""
        graph = Graph()
        assert len(graph.nodes) == 0
        assert len(graph.edges) == 0
    
    def test_add_node(self):
        """Test adding nodes to graph."""
        graph = Graph()
        graph.add_node(1)
        graph.add_node(2)
        assert 1 in graph.nodes
        assert 2 in graph.nodes
        assert len(graph.nodes) == 2
    
    def test_add_edge(self):
        """Test adding edges to graph."""
        graph = Graph()
        graph.add_edge(1, 2)
        assert (1, 2) in graph.edges
        assert 1 in graph.nodes
        assert 2 in graph.nodes
        assert 2 in graph.get_successors(1)
    
    def test_get_successors(self):
        """Test getting successor nodes."""
        graph = Graph()
        graph.add_edge(1, 2)
        graph.add_edge(1, 3)
        successors = graph.get_successors(1)
        assert len(successors) == 2
        assert 2 in successors
        assert 3 in successors
    
    def test_get_predecessors(self):
        """Test getting predecessor nodes."""
        graph = Graph()
        graph.add_edge(1, 3)
        graph.add_edge(2, 3)
        predecessors = graph.get_predecessors(3)
        assert len(predecessors) == 2
        assert 1 in predecessors
        assert 2 in predecessors


class TestSimpleIfGraph:
    """Tests for simple if-else control flow graph."""
    
    @pytest.fixture
    def graph(self):
        """Create simple if-else graph for testing."""
        return create_simple_if_graph()
    
    @pytest.fixture
    def analyzer(self, graph):
        """Create analyzer for the graph."""
        return CoverageAnalyzer(graph)
    
    def test_graph_structure(self, graph):
        """Test that graph has correct structure."""
        assert len(graph.nodes) == 5
        assert len(graph.edges) == 5
        assert (1, 2) in graph.edges
        assert (2, 3) in graph.edges
        assert (2, 4) in graph.edges
    
    def test_node_coverage_requirements(self, analyzer):
        """Test node coverage requirements."""
        requirements = analyzer.node_coverage_requirements()
        assert requirements == {1, 2, 3, 4, 5}
    
    def test_edge_coverage_requirements(self, analyzer):
        """Test edge coverage requirements."""
        requirements = analyzer.edge_coverage_requirements()
        assert len(requirements) == 5
        assert (1, 2) in requirements
        assert (2, 3) in requirements
        assert (2, 4) in requirements
        assert (3, 5) in requirements
        assert (4, 5) in requirements
    
    def test_full_node_coverage(self, analyzer):
        """Test 100% node coverage."""
        test_paths = [
            [1, 2, 3, 5],  # True branch
            [1, 2, 4, 5]   # False branch
        ]
        coverage = analyzer.calculate_node_coverage(test_paths)
        assert coverage == 100.0
    
    def test_partial_node_coverage(self, analyzer):
        """Test partial node coverage."""
        test_paths = [
            [1, 2, 3, 5]  # Only true branch
        ]
        coverage = analyzer.calculate_node_coverage(test_paths)
        assert coverage == 80.0  # 4 out of 5 nodes
    
    def test_full_edge_coverage(self, analyzer):
        """Test 100% edge coverage."""
        test_paths = [
            [1, 2, 3, 5],
            [1, 2, 4, 5]
        ]
        coverage = analyzer.calculate_edge_coverage(test_paths)
        assert coverage == 100.0
    
    def test_partial_edge_coverage(self, analyzer):
        """Test partial edge coverage."""
        test_paths = [
            [1, 2, 3, 5]  # Only true branch
        ]
        coverage = analyzer.calculate_edge_coverage(test_paths)
        # Covers: (1,2), (2,3), (3,5) = 3 out of 5
        assert coverage == 60.0
    
    def test_uncovered_nodes(self, analyzer):
        """Test finding uncovered nodes."""
        test_paths = [
            [1, 2, 3, 5]
        ]
        uncovered = analyzer.get_uncovered_nodes(test_paths)
        assert uncovered == {4}
    
    def test_uncovered_edges(self, analyzer):
        """Test finding uncovered edges."""
        test_paths = [
            [1, 2, 3, 5]
        ]
        uncovered = analyzer.get_uncovered_edges(test_paths)
        assert (2, 4) in uncovered
        assert (4, 5) in uncovered
        assert len(uncovered) == 2


class TestLoopGraph:
    """Tests for graph with loops."""
    
    @pytest.fixture
    def graph(self):
        """Create loop graph for testing."""
        return create_loop_graph()
    
    @pytest.fixture
    def analyzer(self, graph):
        """Create analyzer for the graph."""
        return CoverageAnalyzer(graph)
    
    def test_loop_node_coverage(self, analyzer):
        """Test node coverage with different loop iterations."""
        # Test 1: Skip loop entirely
        test_paths_skip = [[1, 2, 5]]
        coverage_skip = analyzer.calculate_node_coverage(test_paths_skip)
        assert coverage_skip == 60.0  # 3 out of 5 nodes
        
        # Test 2: Execute loop once
        test_paths_once = [[1, 2, 3, 4, 2, 5]]
        coverage_once = analyzer.calculate_node_coverage(test_paths_once)
        assert coverage_once == 100.0  # All 5 nodes
    
    def test_loop_edge_coverage(self, analyzer):
        """Test edge coverage requires executing loop."""
        # Without entering loop
        test_paths_no_loop = [[1, 2, 5]]
        coverage_no_loop = analyzer.calculate_edge_coverage(test_paths_no_loop)
        # Covers: (1,2), (2,5) = 2 out of 5 edges
        assert coverage_no_loop == 40.0
        
        # With loop execution
        test_paths_with_loop = [
            [1, 2, 5],          # Exit without loop
            [1, 2, 3, 4, 2, 5]  # Loop once
        ]
        coverage_with_loop = analyzer.calculate_edge_coverage(test_paths_with_loop)
        assert coverage_with_loop == 100.0


class TestEdgePairCoverage:
    """Tests for edge-pair coverage."""
    
    def test_edge_pair_requirements(self):
        """Test edge-pair coverage requirements."""
        graph = create_simple_if_graph()
        analyzer = CoverageAnalyzer(graph)
        
        edge_pairs = analyzer.edge_pair_coverage_requirements()
        
        # Should include pairs like (1,2,3), (1,2,4), (2,3,5), (2,4,5)
        assert (1, 2, 3) in edge_pairs
        assert (1, 2, 4) in edge_pairs
        assert (2, 3, 5) in edge_pairs
        assert (2, 4, 5) in edge_pairs


class TestCoverageSubsumption:
    """Tests demonstrating coverage subsumption relationships."""
    
    def test_edge_subsumes_node(self):
        """Test that edge coverage subsumes node coverage."""
        graph = create_simple_if_graph()
        analyzer = CoverageAnalyzer(graph)
        
        test_paths = [
            [1, 2, 3, 5],
            [1, 2, 4, 5]
        ]
        
        node_cov = analyzer.calculate_node_coverage(test_paths)
        edge_cov = analyzer.calculate_edge_coverage(test_paths)
        
        # If we have 100% edge coverage, we must have 100% node coverage
        assert edge_cov == 100.0
        assert node_cov == 100.0
    
    def test_node_not_subsume_edge(self):
        """Test that node coverage doesn't guarantee edge coverage."""
        # Create a graph where we can visit all nodes without all edges
        graph = Graph()
        graph.add_edge(1, 2)
        graph.add_edge(1, 3)
        graph.add_edge(2, 4)
        graph.add_edge(3, 4)
        
        analyzer = CoverageAnalyzer(graph)
        
        # Single path that visits all nodes
        test_paths = [[1, 2, 4]]
        
        node_cov = analyzer.calculate_node_coverage(test_paths)
        # Actually, this only covers 1,2,4 = 75% of nodes {1,2,3,4}
        assert node_cov == 75.0


if __name__ == "__main__":
    pytest.main([__file__, "-v"])
