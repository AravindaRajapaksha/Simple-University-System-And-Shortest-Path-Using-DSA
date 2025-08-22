#Import Other Python classess in other python files in my project

from Event import Event
from MaxHeap import MaxHeap
from Graph_ShortestPath import Graph
from LecRooms import Room
from LecRooms import RoomManager



if __name__ == "__main__":
    print("\n\n********** Event Scheduler **********\n")


    #Create the Custom maxheap to Store Events
    scheduler = MaxHeap()

    #Adding Events in different Priority level
    scheduler.insert(Event("E101", "Lecture", "Room A", "09:00", "10:00", 3))
    scheduler.insert(Event("E102", "Meeting", "Room B", "10:00", "11:00", 1))
    scheduler.insert(Event("E103", "Seminar", "Room C", "11:00", "12:00", 2))
    scheduler.display() # Display the Events

    print("\n********** Top Priority Event **********\n")
    print(scheduler.extract_max()) # Print the Highest Priority Event

    print("\n********** Room Manager **********\n")
    rm = RoomManager()

    #Adding Rooms and display Available Room
    rm.add_room("Room A")
    rm.add_room("Room B")
    rm.reserve_room("Room A")
    rm.display_rooms()

    print("\n**********University Map Routing**********")

    #create the Graph or University Map routing
    graph = Graph()
    graph.add_edge("Entrance", "Block 07 Auditorium", 5)
    graph.add_edge("Block 07 Auditorium", "Exam Hall 01", 10)
    graph.add_edge("Exam Hall 01", "Library", 3)

    #Print the Shortest Paths from Entrance to other nodes
    graph.shortest_path("Entrance")

