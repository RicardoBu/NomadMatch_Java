package nomadmatch.model;

import jakarta.persistence.*;

@Entity
@Table(name = "events")
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idevents;

    private String image;
    private String location;
    private String participants;
    private String starts;
    private String ends;

    public Integer getIdevents() { return idevents; }
    public void setIdevents(Integer idevents) { this.idevents = idevents; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getParticipants() { return participants; }
    public void setParticipants(String participants) { this.participants = participants; }

    public String getStarts() { return starts; }
    public void setStarts(String starts) { this.starts = starts; }

    public String getEnds() { return ends; }
    public void setEnds(String ends) { this.ends = ends; }
}
