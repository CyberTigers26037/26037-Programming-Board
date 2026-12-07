package org.firstinspires.ftc.teamcode.richard;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;


@SuppressWarnings("unused")
@TeleOp(name ="Richard MotorTest")
public class MotorTest extends OpMode{
    private DcMotor motor;

    @Override
    public void init() {
        motor = hardwareMap.get(DcMotor.class, "motor");

    }

    @Override
    public void loop() {
        motor.setPower(gamepad1.left_stick_y);

    }
}
