package main;

class TimeController {
    long startTime;

    void start() {
        startTime = System.currentTimeMillis();
    }

    double now() {
        return (System.currentTimeMillis() - startTime) / 1000.0;
    }
}
