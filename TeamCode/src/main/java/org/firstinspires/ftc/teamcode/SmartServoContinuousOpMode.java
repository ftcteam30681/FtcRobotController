package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;

@TeleOp(name = "Smart Servo Continuous Example")
public class SmartServoContinuousOpMode extends LinearOpMode {

    private CRServo myContinuousServo;

    @Override
    public void runOpMode() {
        // Match the exact name from your Driver Station Robot Configuration
        myContinuousServo = hardwareMap.get(CRServo.class, "my_servo");

        // Ensure the servo starts stopped
        myContinuousServo.setPower(0.0);

        waitForStart();

        while (opModeIsActive()) {
            if (gamepad1.a) {
                myContinuousServo.setPower(1.0);   // Full speed forward
            } else if (gamepad1.b) {
                myContinuousServo.setPower(-1.0);  // Full speed reverse
            } else {
                myContinuousServo.setPower(0.0);   // Stop
            }

            telemetry.addData("Servo Power", myContinuousServo.getPower());
            telemetry.update();
        }

        // Explicitly stop the servo when the OpMode ends
        myContinuousServo.setPower(0.0);
    }
}

