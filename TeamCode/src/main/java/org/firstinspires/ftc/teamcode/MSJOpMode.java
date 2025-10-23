/* Copyright (c) 2017 FIRST. All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without modification,
 * are permitted (subject to the limitations in the disclaimer below) provided that
 * the following conditions are met:
 *
 * Redistributions of source code must retain the above copyright notice, this list
 * of conditions and the following disclaimer.
 *
 * Redistributions in binary form must reproduce the above copyright notice, this
 * list of conditions and the following disclaimer in the documentation and/or
 * other materials provided with the distribution.
 *
 * Neither the name of FIRST nor the names of its contributors may be used to endorse or
 * promote products derived from this software without specific prior written permission.
 *
 * NO EXPRESS OR IMPLIED LICENSES TO ANY PARTY'S PATENT RIGHTS ARE GRANTED BY THIS
 * LICENSE. THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS
 * "AS IS" AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO,
 * THE IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
 * ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE LIABLE
 * FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL
 * DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR
 * SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER
 * CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY,
 * OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE
 * OF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */

package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.util.Range;

import java.util.concurrent.TimeUnit;

/**
 * This file contains an minimal example of a Linear "OpMode". An OpMode is a 'program' that runs in either
 * the autonomous or the teleop period of an FTC match. The names of OpModes appear on the menu
 * of the FTC Driver Station. When an selection is made from the menu, the corresponding OpMode
 * class is instantiated on the Robot Controller and executed.
 *
 * This particular OpMode just executes a basic Tank Drive Teleop for a two wheeled robot
 * It includes all the skeletal structure that all linear OpModes contain.
 *
 * Use Android Studios to Copy this Class, and Paste it into your team's code folder with a new name.
 * Remove or comment out the @Disabled line to add this opmode to the Driver Station OpMode list
 */

/**
 * Gamepad1: Driver
 * Gamepad2: Controller
 */

@TeleOp(name="Basic: MSJ Linear OpMode V2", group="Linear Opmode")
//@Disabled
public class MSJOpMode extends LinearOpMode {
    // W Boilerplate
    MSJHardware robot = new MSJHardware();
    private final ElapsedTime runtime = new ElapsedTime();

    // Initial encoder values; useful for movement macros
    // To move to a position:
    // - determine an offset
    // - add it to the initial value
    // - move the motor to that position
    // private double exampleHardwareInit = 0;

    // GoalPos, Motor, Speed in god knows what units ... Thanks connor
    public void moveTo(double Position, DcMotor motor, double Speed) {
        boolean running = true;
        // Initial time
        long startTime = runtime.time(TimeUnit.SECONDS);
        while (running) {
            // Position of motor
            double currentPos = motor.getCurrentPosition();
            // 15 degrees of buffer - What the hell? It's 5 now.
            if (currentPos > (Position + 5)) {
                motor.setPower(-Speed);
            } else if (currentPos < (Position - 5)) {
                motor.setPower(Speed);
            } else {
                // If in position, reset
                running = false;
            }
            if ((runtime.time(TimeUnit.SECONDS)-startTime) >= 5) {
                // If 5+ seconds, reset
                running = false;
            }
            if (!running) {
                // If the loop is no longer running, stop the motor
                motor.setPower(0);
            }
        }
    }

    // ALL functions that end with Macro can be fine tuned,
    // to do so start from the starting position and calculate the offsets -CW

    @Override
    public void runOpMode() {
        robot.init(hardwareMap);
        telemetry.addData("Status", "Initialized");
        telemetry.update();

        // Most robots need the motor on one side to be reversed to drive forward
        // Reverse the motor that runs backwards when connected directly to the battery

        // Wait for the game to start (driver presses PLAY)
        waitForStart();
        runtime.reset();

        // Run until the end of the match (driver presses STOP)
        while (opModeIsActive()) {
            /*telemetry.addData("Path0", "Starting at %7d :%7d",
                    robot.frontLeftMotor.getCurrentPosition(),
                    robot.frontRightMotor.getCurrentPosition(),
                    robot.backLeftMotor.getCurrentPosition(),
                    robot.backRightMotor.getCurrentPosition()
            );*/
            //telemetry.addData("","");

            double frontRightPower = 1;
            double frontLeftPower = 1;
            double backRightPower = 1;
            double backLeftPower = 1;

            double lsx = gamepad1.left_stick_x;
            double rsx = gamepad1.right_stick_x;
            double lsy = gamepad1.left_stick_y;
            //double rsy = gamepad1.right_stick_y;

            /*
            frontRightPower = -Range.clip(lsx + lsy + rsx, -0.7, 0.7);
            frontLeftPower = -Range.clip(rsx + lsx - lsy, -0.7, 0.7);
            backRightPower = Range.clip(lsx - lsy - rsx, -0.7, 0.7);
            backLeftPower = -Range.clip(lsx + lsy - rsx, -0.7, 0.7);
             */

            robot.frontRightMotor.setPower(frontRightPower);
            robot.frontLeftMotor.setPower(frontLeftPower);
            robot.backRightMotor.setPower(backRightPower);
            robot.backLeftMotor.setPower(backLeftPower);

            telemetry.addData("Front Right Motor", "frontRightMotor", frontRightPower);
            telemetry.addData("Front Left Motor", "frontLeftMotor", frontLeftPower);
            telemetry.addData("Back Right Motor", "backRightMotor", backRightPower);
            telemetry.addData("Back Left Motor", "backLeftMotor", backLeftPower);
            telemetry.update();
        }
    }
}
