package vit.devops.macse639;
import java.util.*;
class Train {
    private String model;
    private String trainId;

    public Train(String trainId, String model) {
        this.trainId = trainId;
        this.model   = model;
    }

    public String getModel()   { return model; }
    public String getTrainId() { return trainId; }
    public void setModel(String model)     { this.model   = model; }
    public void setTrainId(String trainId) { this.trainId = trainId; }

    @Override
    public String toString() {
        return "Train { ID: " + trainId + ", Model: " + model + " }";
    }
}
