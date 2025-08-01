/*
 * Copyright 2025 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package androidx.compose.ui.backhandler

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEvent
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.type
import androidx.navigationevent.NavigationEventDispatcher
import androidx.navigationevent.NavigationEventDispatcherOwner
import androidx.navigationevent.NavigationEventInputHandler

@OptIn(ExperimentalComposeUiApi::class)
internal class DesktopBackGestureDispatcher : BackGestureDispatcher() {
    private val desktopInputHandler = NavigationEventInputHandler(navigationEventDispatcher)

    private val delegateListener = object: BackGestureListener {
        override var enabled = true
        override var active = true

        override fun onStarted() {
            activeListener?.onStarted()
        }

        override fun onProgressed(event: BackEventCompat) {
            activeListener?.onProgressed(event)
        }

        override fun onCancelled() {
            activeListener?.onCancelled()
        }

        override fun onCompleted() {
            activeListener?.onCompleted()
            desktopInputHandler.sendOnCompleted()
        }

    }

    fun onKeyEvent(event: KeyEvent): Boolean {
        return handleBackKeyEvent(event, delegateListener)
    }
}