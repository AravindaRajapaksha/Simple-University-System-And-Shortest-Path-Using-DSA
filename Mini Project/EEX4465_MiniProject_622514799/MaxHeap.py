#Create the maxHeap class to maage events by Priority

class MaxHeap:
    def __init__(self):
        self.heap = []


    #Insert The New Evet to heap
    def insert(self, event):
        self.heap.append(event)
        self._heapify_up(len(self.heap) - 1)



    #Restore the priority bottom to top
    def _heapify_up(self, index):
        while index > 0 and self.heap[index] > self.heap[(index - 1) // 2]:
            self.heap[index], self.heap[(index - 1) // 2] = self.heap[(index - 1) // 2], self.heap[index]
            index = (index - 1) // 2



    #Remove And return the High Priority event
    def extract_max(self):
        if len(self.heap) == 0:
            return None
        if len(self.heap) == 1:
            return self.heap.pop()
        root = self.heap[0]
        self.heap[0] = self.heap.pop()
        self._heapify_down(0)
        return root




    #Restore heap priority top to bottom
    def _heapify_down(self, index):
        largest = index
        left = 2 * index + 1
        right = 2 * index + 2

        if left < len(self.heap) and self.heap[left] > self.heap[largest]:
            largest = left
        if right < len(self.heap) and self.heap[right] > self.heap[largest]:
            largest = right

        if largest != index:
            self.heap[index], self.heap[largest] = self.heap[largest], self.heap[index]
            self._heapify_down(largest)

    #print The all Events in heap
    def display(self):
        for event in self.heap:
            print(event)