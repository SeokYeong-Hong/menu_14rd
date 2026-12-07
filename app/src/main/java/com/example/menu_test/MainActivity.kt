package com.example.menu_test

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.roundToInt

class MainActivity : AppCompatActivity(), View.OnClickListener {

    lateinit var ivObjA: ImageView
    lateinit var ivObjB: ImageView
    lateinit var ivObjOp: ImageView
    lateinit var ivObjResult: ImageView
    lateinit var ivObjResult0: ImageView

    // 숫자 이미지
    var number = intArrayOf(
        R.drawable.num0,
        R.drawable.num1,
        R.drawable.num2,
        R.drawable.num3,
        R.drawable.num4,
        R.drawable.num5,
        R.drawable.num6,
        R.drawable.num7,
        R.drawable.num8,
        R.drawable.num9
    )

    // 선택 버튼 이미지
    var btnNumber = intArrayOf(
        R.drawable.btn0,
        R.drawable.btn1,
        R.drawable.btn2,
        R.drawable.btn3,
        R.drawable.btn4,
        R.drawable.btn5,
        R.drawable.btn6,
        R.drawable.btn7,
        R.drawable.btn8,
        R.drawable.btn9
    )

    // 선택 버튼 ID
    var buttonChoice = intArrayOf(
        R.id.buttonChoice1,
        R.id.buttonChoice2,
        R.id.buttonChoice3
    )

    var btnObjChoice: Array<ImageButton?> =
        arrayOfNulls<ImageButton>(3)

    var operator = "+"
    var question = 0
    var select: Int = 0

    // 이전 문제 저장
    var previousA = -1
    var previousResult = -1
    var previousOperator = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        // RESET 버튼 연결
        val buttonReset: Button =
            findViewById(R.id.buttonReset)

        // RESET 버튼 클릭 시 새로운 문제 생성
        buttonReset.setOnClickListener {
            Calulate(operator)
        }

        // 초기 연산자는 더하기
        Calulate("+")
    }

    // 연산 문제 생성
    fun Calulate(operator: String) {

        // 현재 선택한 연산자 저장
        this.operator = operator

        var partA: Int
        var partB: Int
        var result: Int

        ivObjOp = findViewById(R.id.imageViewOp)

        // 이전과 동일한 문제가 나오지 않도록 반복
        do {

            partA = (Math.random() * 9).roundToInt()
            partB = (Math.random() * 9).roundToInt()

            result = 0

            // 연산자에 따른 계산
            when (operator) {

                "+" -> {
                    result = partA + partB

                    ivObjOp.setImageResource(
                        R.drawable.op1
                    )
                }

                "-" -> {
                    result = partA - partB

                    ivObjOp.setImageResource(
                        R.drawable.op2
                    )
                }

                "*" -> {

                    // 모든 선택지가 정답인 경우 방지
                    if (partA == 0) {
                        partA = 1
                    }

                    result = partA * partB

                    ivObjOp.setImageResource(
                        R.drawable.op3
                    )
                }

                "%" -> {

                    // 0으로 나누는 경우 방지
                    if (partA == 0) {
                        partA = 1
                    }

                    if (partB == 0) {
                        partB = 1
                    }

                    // 숫자 교환
                    if (partA < partB) {

                        val swap = partA

                        partA = partB
                        partB = swap
                    }

                    result = partA % partB

                    ivObjOp.setImageResource(
                        R.drawable.op4
                    )
                }
            }

        } while (
            partA == previousA &&
            result == previousResult &&
            operator == previousOperator
        )

        // 현재 문제 저장
        previousA = partA
        previousResult = result
        previousOperator = operator

        // 정답 저장
        question = partB

        // 오답 선택지 생성
        val wrongAnswers = (0..9).filter { candidate ->

            candidate != partB && when (operator) {

                "%" -> {
                    candidate != 0 &&
                            partA % candidate != result
                }

                else -> true
            }

        }.shuffled()

        val wrongAnswer1 = wrongAnswers[0]
        val wrongAnswer2 = wrongAnswers[1]

        // 이미지 뷰 연결
        ivObjA = findViewById(R.id.imageViewA)

        ivObjB = findViewById(R.id.imageViewB)

        ivObjResult0 =
            findViewById(R.id.imageViewResult0)

        ivObjResult =
            findViewById(R.id.imageViewResult)

        // 첫 번째 숫자 이미지 설정
        ivObjA.setImageResource(number[partA])

        // 물음표 이미지 설정
        ivObjB.setImageResource(R.drawable.op6)

        // 결과 앞자리 표시
        ivObjResult0.visibility = View.VISIBLE

        if (result < 0) {

            ivObjResult0.setImageResource(
                R.drawable.op2
            )

        } else if (result < 10) {

            ivObjResult0.visibility = View.GONE

        } else {

            ivObjResult0.setImageResource(
                number[result / 10]
            )
        }

        // 결과 일의 자리 표시
        if (result < 0) {

            ivObjResult.setImageResource(
                number[(result * -1) % 10]
            )

        } else {

            ivObjResult.setImageResource(
                number[result % 10]
            )
        }

        // 정답 버튼 위치 무작위 설정
        val index = (Math.random() * 3).toInt()

        var index2 = index + 1

        if (index2 == 3) {
            index2 = 0
        }

        var index3 = index2 + 1

        if (index3 == 3) {
            index3 = 0
        }

        select = index

        // 버튼 객체 연결
        btnObjChoice[index] =
            findViewById(buttonChoice[index])

        btnObjChoice[index2] =
            findViewById(buttonChoice[index2])

        btnObjChoice[index3] =
            findViewById(buttonChoice[index3])

        // 클릭 리스너 설정
        btnObjChoice[index]?.setOnClickListener(this)

        btnObjChoice[index2]?.setOnClickListener(this)

        btnObjChoice[index3]?.setOnClickListener(this)

        // 버튼 이미지 설정
        btnObjChoice[index]?.setBackgroundResource(
            btnNumber[partB]
        )

        btnObjChoice[index2]?.setBackgroundResource(
            btnNumber[wrongAnswer1]
        )

        btnObjChoice[index3]?.setBackgroundResource(
            btnNumber[wrongAnswer2]
        )
    }

    // 숫자 버튼 클릭 시 정답 확인
    override fun onClick(view: View) {

        if (view.id == buttonChoice[select]) {

            Toast.makeText(
                applicationContext,
                "맞았습니다",
                Toast.LENGTH_SHORT
            ).show()

            // 정답이면 새로운 문제 생성
            Calulate(operator)

        } else {

            Toast.makeText(
                applicationContext,
                "틀렸습니다",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    // 옵션 메뉴 생성
    override fun onCreateOptionsMenu(menu: Menu): Boolean {

        menuInflater.inflate(R.menu.menu, menu)

        return true
    }

    // 옵션 메뉴 항목 선택 처리
    override fun onOptionsItemSelected(
        item: MenuItem
    ): Boolean {

        when (item.itemId) {

            R.id.item01 -> {
                Calulate("+")
                return true
            }

            R.id.item02 -> {
                Calulate("-")
                return true
            }

            R.id.item03 -> {
                Calulate("*")
                return true
            }

            R.id.item04 -> {
                Calulate("%")
                return true
            }
        }

        return super.onOptionsItemSelected(item)
    }
}