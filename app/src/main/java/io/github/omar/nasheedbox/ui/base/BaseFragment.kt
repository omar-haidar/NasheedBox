package io.github.omar.nasheedbox.ui.base

import android.os.Bundle
import androidx.fragment.app.Fragment
import com.google.android.material.transition.MaterialSharedAxis

open class BaseFragment : Fragment() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val sharedAxis = MaterialSharedAxis(MaterialSharedAxis.X, true).apply {
            duration = 350
        }
        enterTransition = sharedAxis
        exitTransition = sharedAxis
        reenterTransition = MaterialSharedAxis(MaterialSharedAxis.X, false).apply { duration = 350 }
        returnTransition = MaterialSharedAxis(MaterialSharedAxis.X, false).apply { duration = 350 }
    }
}