package org.example.costStratergy;

public class HourlyBased implements CostComputing{

    @Override
    public int cost() {
//        1->10, 2->15
        return 15;
    }
}
