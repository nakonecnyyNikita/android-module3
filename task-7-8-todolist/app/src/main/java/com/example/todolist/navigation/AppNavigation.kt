package com.example.todolist.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.todolist.presentation.ui.screen.TodoDetailScreen
import com.example.todolist.presentation.ui.screen.TodoListScreen
import com.example.todolist.presentation.viewmodel.TodoViewModel
import kotlinx.serialization.Serializable

@Serializable
object TodoList

@Serializable
data class TodoDetail(val id: Int)

@Composable
fun AppNavigation(viewModel: TodoViewModel) {
    val navController = rememberNavController()
    val state by viewModel.state.collectAsStateWithLifecycle()

    NavHost(navController = navController, startDestination = TodoList) {
        composable<TodoList> {
            TodoListScreen(
                state = state,
                onTodoClick = { id -> navController.navigate(TodoDetail(id)) },
                onToggle = viewModel::onToggle
            )
        }
        composable<TodoDetail> { backStackEntry ->
            val route = backStackEntry.toRoute<TodoDetail>()
            TodoDetailScreen(
                todo = state.todos.find { it.id == route.id },
                onBack = { navController.popBackStack() }
            )
        }
    }
}
