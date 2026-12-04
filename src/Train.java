/**
 * this class contains data to model a train and his current status
 * more general info like the train type should be put into a superclass (eg.
 * the am96 and so on)
 */
public class Train {

  private String code;
  private boolean inService;
  private boolean electric;
  private boolean engine;
  private boolean battery;

  public Train(String code, boolean electric, boolean engine, boolean battery) {
    this.code = code;
    this.inService = true;
    this.electric = electric;
    this.engine = engine;
    this.battery = battery;
  }

  public String getCode() {
    return code;
  }

  public boolean isInService() {
    return inService;
  }

  public void declareBroken() {
    inService = false;
  }

  public void declareInService() {
    inService = true;
  }

  public boolean isElectric() {
    return electric;
  }

  public boolean isEngine() {
    return engine;
  }

  public boolean isBattery() {
    return battery;
  }
}
