use laravel::{
    Error, Result,
    http::{IntoResponse, Json, Query, Response, StatusCode},
    model::{create, update},
    validation::Valid,
};

use crate::models::{exercise::Exercise, muscle_group::MuscleGroup};

#[laravel::query]
pub struct ReadExercises {
    pub query: Option<String>,
    pub muscle_group: Option<MuscleGroup>,
}

pub async fn read(query: Query<ReadExercises>) -> Result<Json<Vec<Exercise>>> {
    let muscle_group = query.muscle_group.clone();

    let exercises = match &query.query {
        Some(query) => {
            Exercise::search(query)
                .when_some(muscle_group, |builder, muscle_group| {
                    builder.filter(Exercise::muscle_group.eq(muscle_group))
                })
                .get()
                .await?
        }
        None => {
            Exercise::query()
                .when_some(muscle_group, |builder, muscle_group| {
                    builder.filter(Exercise::muscle_group.eq(muscle_group))
                })
                .get()
                .await?
        }
    };

    Ok(Json(exercises))
}

#[laravel::input(fills = Exercise)]
#[validate(anyone)]
pub struct NewExercise {
    pub name: String,
    pub description: Option<String>,
    pub muscle_group: MuscleGroup,
    pub equipment: String,
}

pub async fn store(Valid(exercise): Valid<NewExercise>) -> Result<Json<Exercise>> {
    let created_exercise = create!(Exercise { ..exercise }).await?;

    Ok(Json(created_exercise))
}

#[laravel::input(fills = Exercise)]
#[validate(anyone)]
pub struct EditExercise {
    pub name: String,
    pub description: Option<String>,
    pub muscle_group: MuscleGroup,
    pub equipment: String,
}

pub async fn update(
    mut exercise: Exercise,
    Valid(edit_exercise): Valid<EditExercise>,
) -> Result<(), Error> {
    update!(exercise { ..edit_exercise }).await
}

pub async fn delete(exercise: Exercise) -> Result<Response> {
    exercise.delete().await?;

    Ok("Deleted".with_status(StatusCode::NO_CONTENT))
}
