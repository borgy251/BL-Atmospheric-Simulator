package main.atmosphere;

import main.util.Vector3;

public class AtmosphericProfile {

    private int[] temperature, dewpoint;
    private Vector3[] wind;

    public AtmosphericProfile() {}

    public AtmosphericProfile(int[] temperature, int[] dewpoint, int[] wind) {}

    public AtmosphericProfile(AtmosphericProfile profile) {}

}
