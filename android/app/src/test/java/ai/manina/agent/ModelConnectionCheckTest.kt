package ai.manina.agent

import ai.manina.agent.ui.ModelConnectionCheck
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ModelConnectionCheckTest {
    @Test fun acceptsVisionAnswersInDifferentLanguages() {
        assertTrue(ModelConnectionCheck.passed("red"))
        assertTrue(ModelConnectionCheck.passed("Red."))
        assertTrue(ModelConnectionCheck.passed("The dominant color is red."))
        assertTrue(ModelConnectionCheck.passed("红色"))
        assertTrue(ModelConnectionCheck.passed("图片是红色"))
        assertTrue(ModelConnectionCheck.passed("主色调：红"))
        assertTrue(ModelConnectionCheck.passed("不是蓝色，是红色"))
    }

    @Test fun rejectsRefusalsAndWrongColors() {
        assertFalse(ModelConnectionCheck.passed(""))
        assertFalse(ModelConnectionCheck.passed("blue"))
        assertFalse(ModelConnectionCheck.passed("does not support images"))
        assertFalse(ModelConnectionCheck.passed("不支持图片输入"))
        assertFalse(ModelConnectionCheck.passed("无法识别红色"))
        assertFalse(ModelConnectionCheck.passed("Only text is supported"))
    }
}
