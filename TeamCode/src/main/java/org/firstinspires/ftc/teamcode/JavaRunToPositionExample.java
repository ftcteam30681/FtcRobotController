package org.firstinspires.ftc.teamcode;
// import lines were omitted. OnBotJava will add them automatically.
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.hardware.limelightvision.LLResult;

import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;

@TeleOp
public class JavaRunToPositionExample extends LinearOpMode {
    DcMotorEx motor;
    private Limelight3A limelight;

    @Override
    public void runOpMode() {
        motor = hardwareMap.get(DcMotorEx.class, "Motor");
        limelight = hardwareMap.get(Limelight3A.class, "limelight");
        telemetry.setMsTransmissionInterval(11);

        limelight.pipelineSwitch(0);

        limelight.start();

        LLResult result = limelight.getLatestResult();
        if (result != null) {
            if (result.isValid()) {
                Pose3D botpose = result.getBotpose();
                telemetry.addData("tx", result.getTx());
                telemetry.addData("ty", result.getTy());
                telemetry.addData("found THING", null);
                telemetry.addData("Botpose", botpose.toString());
                motor.setPower(0);

            }


        // Reset the encoder during initialization
        motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            waitForStart();


            // Set the motor's target position to 300 ticks
            motor.setTargetPosition(100);

            // Switch to RUN_TO_POSITION mode
            motor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

            // Start the motor moving by setting the max velocity to 200 ticks per second
            motor.setVelocity(200);
            if (result.isValid()) {
                telemetry.addData("found THING", null);
                motor.setPower(0);
                motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
            } else {
                motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
                motor.setPower(0);
                motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

                waitForStart();

                // Set the motor's target position to 300 ticks
                motor.setTargetPosition(-100);

                // Switch to RUN_TO_POSITION mode
                motor.setMode(DcMotor.RunMode.RUN_TO_POSITION);

                // Start the motor moving by setting the max velocity to 200 ticks per second
                motor.setVelocity(200);
            }

            // While the Op Mode is running, show the motor's status via telemetry
            while (opModeIsActive()) {
                telemetry.addData("velocity", motor.getVelocity());
                telemetry.addData("position", motor.getCurrentPosition());
                telemetry.addData("is at target", !motor.isBusy());
                telemetry.update();
            }


    }
}}