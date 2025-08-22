import heapq #This used for priority queue

#I created this class for represent the graph
class Graph:
    def __init__(self):
        self.adjacency_list = {}  #In this dictionary store the Graph Connections

    #Add Edge between two Nodes
    def add_edge(self, from_node, to_node, weight):
        self.adjacency_list.setdefault(from_node, []).append((to_node, weight))
        self.adjacency_list.setdefault(to_node, []).append((from_node, weight))  # undirected


    #Find out The Shortest path From SartedNode
    def shortest_path(self, start):
        distances = {node: float('inf') for node in self.adjacency_list}
        distances[start] = 0
        pq = [(0, start)]

        while pq:
            current_distance, current_node = heapq.heappop(pq)

            if current_distance > distances[current_node]: #In this condition do,Skip it, if this path longer that Already Known path
                continue


            for neighbor, weight in self.adjacency_list[current_node]:
                distance = current_distance + weight

                #In This Condition,Update the distance, If calculated Distance is Shorter than th known one
                if distance < distances[neighbor]:
                    distances[neighbor] = distance
                    heapq.heappush(pq, (distance, neighbor))#Add the Neibhor to the Priority queue

        #Print The Shortest distance from the start node
        print(f"\nShortest paths from {start} \n")
        for node, dist in distances.items():
            print(f"To {node} = {dist}")