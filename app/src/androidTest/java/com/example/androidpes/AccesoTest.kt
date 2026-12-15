package com.example.androidpes

import androidx.test.core.app.ActivityScenario
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.Espresso.pressBack
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.action.ViewActions.replaceText
import androidx.test.espresso.action.ViewActions.scrollTo
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.hasFocus
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class AccesoTest {
    @Test
    fun laPortadaAbreAmbosFormularios() {
        ActivityScenario.launch(MainActivity::class.java).use {
            pulsar(R.id.botonRegistro)
            onView(withText(R.string.titulo_registro)).check(matches(isDisplayed()))
            pulsar(R.id.botonVolver)
            onView(withText(R.string.bienvenida)).check(matches(isDisplayed()))

            pulsar(R.id.botonInicioSesion)
            onView(withText(R.string.titulo_sesion)).check(matches(isDisplayed()))
            pressBack()
            onView(withText(R.string.bienvenida)).check(matches(isDisplayed()))
        }
    }

    @Test
    fun cambiarDeFormularioNoAcumulaPantallas() {
        ActivityScenario.launch(MainActivity::class.java).use {
            pulsar(R.id.botonInicioSesion)
            pulsar(R.id.botonRegistro)
            onView(withText(R.string.titulo_registro)).check(matches(isDisplayed()))
            pulsar(R.id.botonInicioSesion)
            onView(withText(R.string.titulo_sesion)).check(matches(isDisplayed()))
            pressBack()
            onView(withText(R.string.bienvenida)).check(matches(isDisplayed()))
        }
    }

    @Test
    fun elInicioDeSesionRequiereCorreoValidoYContrasena() {
        ActivityScenario.launch(InicioSesionActivity::class.java).use {
            escribir(R.id.correo, "correo-incompleto")
            pulsar(R.id.botonEntrar)
            onView(withText(R.string.error_correo)).check(matches(isDisplayed()))
            onView(withText(R.string.error_contrasena)).check(matches(isDisplayed()))
        }
    }

    @Test
    fun elRegistroVacioIndicaLosCamposPendientesYEnfocaElNombre() {
        ActivityScenario.launch(RegistroActivity::class.java).use {
            pulsar(R.id.botonCrearCuenta)
            onView(withId(R.id.nombre)).check(matches(hasFocus()))
            onView(withText(R.string.error_nombre)).check(matches(isDisplayed()))
            onView(withText(R.string.error_falta_confirmacion)).perform(scrollTo())
                .check(matches(isDisplayed()))
        }
    }

    @Test
    fun elRegistroCompruebaLaConfirmacionDeContrasena() {
        ActivityScenario.launch(RegistroActivity::class.java).use {
            escribir(R.id.nombre, "Prueba")
            escribir(R.id.correo, "prueba@example.com")
            escribir(R.id.contrasena, "una-clave")
            escribir(R.id.confirmacion, "otra-clave")
            pulsar(R.id.botonCrearCuenta)
            onView(withText(R.string.error_confirmacion)).check(matches(isDisplayed()))
            escribir(R.id.confirmacion, "una-clave")
            pulsar(R.id.botonCrearCuenta)
            onView(withText(R.string.datos_validados)).check(matches(isDisplayed()))
        }
    }

    private fun pulsar(id: Int) {
        onView(withId(id)).perform(scrollTo(), click())
    }

    private fun escribir(id: Int, texto: String) {
        onView(withId(id)).perform(scrollTo(), replaceText(texto), closeSoftKeyboard())
    }
}
