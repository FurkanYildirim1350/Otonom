package frc.robot;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.Timer;

public class Robot extends TimedRobot {
  private final SparkMax motor = new SparkMax(1, MotorType.kBrushless);
  private final Timer timer = new Timer();

  @Override
  public void autonomousInit() {
    timer.restart();
  }

  @Override
  public void autonomousPeriodic() {
    motor.set(timer.get() < 2.0 ? 0.35 : 0.0);
  }
}