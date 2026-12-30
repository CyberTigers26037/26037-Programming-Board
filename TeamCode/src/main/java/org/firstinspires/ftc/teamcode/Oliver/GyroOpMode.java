package org.firstinspires.ftc.teamcode.Oliver;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.Oliver.ProgrammingBoard8;

@TeleOp(name = "Oliver GyroOpMode")
public class GyroOpMode extends OpMode {
    ProgrammingBoard8 board = new ProgrammingBoard8();
    @Override
    public void init() {
        board.init(hardwareMap);
    }

    @Override
    public void loop() {
        board.setMotorSpeed(board.getHeading(AngleUnit.DEGREES) / 180.0);
        telemetry.addData("Our Heading Degrees", board.getHeading(AngleUnit.DEGREES));
        telemetry.addData("Our Heading Radians", board.getHeading(AngleUnit.RADIANS));
    }
}