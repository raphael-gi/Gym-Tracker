use laravel::model::model;

#[model]
pub struct Set {
    pub id: i64,
    pub exercise_id: i64,
    pub weight: f32,
    pub reps: Option<i32>,
    pub date: i64,
}
