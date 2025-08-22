#create Event Class
#Such as a Lecture,Meetings,Seminar
class Event:
    def __init__(self, event_id, event_type, location, start_time, end_time, priority):

        #Store The Event Informations
        self.event_id = event_id
        self.event_type = event_type
        self.location = location
        self.start_time = start_time
        self.end_time = end_time
        self.priority = priority  # 3 = Mandatory, 2 = High-profile, 1 = Optional

    def __lt__(self, other):
        return self.priority < other.priority

    def __str__(self):
        return f"{self.event_id} | {self.event_type} | Priority: {self.priority} | {self.location} ({self.start_time}-{self.end_time})"