#This code used For Manage the Availabe rooms and Track the Facility Avilable


#In this class represent The rooms and Their Availability
class Room:
    def __init__(self, name):
        self.name = name
        self.available = True

    def reserve(self):
        self.available = False

    def release(self):
        self.available = True

    def __str__(self):
        return f"{self.name} (Available: {self.available})"


#In this class Manage multiple Rooms and Their Availability
class RoomManager:
    def __init__(self):
        self.rooms = {}

    def add_room(self, name):
        self.rooms[name] = Room(name)

    def is_available(self, name):
        return self.rooms.get(name).available if name in self.rooms else False

    def reserve_room(self, name):
        if name in self.rooms:
            self.rooms[name].reserve()

    def release_room(self, name):
        if name in self.rooms:
            self.rooms[name].release()

    def display_rooms(self):
        for room in self.rooms.values():
            print(room)
