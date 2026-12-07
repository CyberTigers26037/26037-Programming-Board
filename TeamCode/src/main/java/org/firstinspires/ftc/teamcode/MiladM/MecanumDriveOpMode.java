package org.firstinspires.ftc.teamcode.MiladM;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp(name="MiladM MecanumDriveOpMode")
public class MecanumDriveOpMode extends OpMode {
    private DcMotor frontLeftDrive;

    @Override
    public void init() {
        frontLeftDrive = hardwareMap.get(DcMotor.class, "left_front_drive");
    }

    @Override
    public void loop() {
        double forward = -gamepad1.left_stick_y;
        double frontLeftPower = forward;

        frontLeftDrive.setPower(frontLeftPower);
    }
}
