package com.superkookai.constraintapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ChainStyle
import androidx.constraintlayout.compose.ConstraintLayout

@Composable
fun ConstraintLayoutScreen() {
    ConstraintLayout(
        modifier = Modifier.fillMaxSize()
    ) {
        //reference to composables who need to contraint with constrainAs Modifier
        val (box1,box2,text) = createRefs()

        //Guidelines
        val guideline1 = createGuidelineFromStart(0.05f)
        val guideline2 = createGuidelineFromTop(fraction = 0.1f)

        //Barriers
        val barrier1 = createEndBarrier(box1,box2)

        Box(modifier = Modifier
            .size(100.dp)
            .background(Color.Red)
            .constrainAs(box1) {
                //define constraint to other composables relatively or parent layout
//                top.linkTo(parent.top, margin = 100.dp)
//                start.linkTo(parent.start, margin = 40.dp)
                top.linkTo(guideline2)
                start.linkTo(guideline1)
            },
            contentAlignment = Alignment.Center
        ) {
            Text("Box1")
        }

        Box(modifier = Modifier
            .size(250.dp)
            .background(Color.Green)
            .constrainAs(box2) {
                //define constraint to other composables relatively or parent layout
                top.linkTo(box1.bottom, margin = 20.dp)
//                start.linkTo(parent.start, margin = 30.dp)
                start.linkTo(guideline1)
            },
            contentAlignment = Alignment.Center
        ) {
            Text("Box2")
        }

        Text("Hello ConstraintLayout",
            modifier = Modifier.constrainAs(text) {
                top.linkTo(box2.bottom, margin = 16.dp)
//                end.linkTo(parent.end, margin = 16.dp)
//                start.linkTo(guideline1)
                start.linkTo(barrier1, margin = 16.dp)
            })

        //Chains
        createVerticalChain(
            box1,box2, chainStyle = ChainStyle.Spread
        )
    }
}