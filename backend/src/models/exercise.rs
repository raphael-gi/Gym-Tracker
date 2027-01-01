use laravel::{model::model, search::Searchable};

use crate::models::muscle_group::MuscleGroup;

#[model(searchable)]
pub struct Exercise {
    pub id: i64,
    #[search]
    pub name: String,
    #[search]
    pub description: Option<String>,
    pub muscle_group: MuscleGroup,
    pub equipment: String,
}

impl Searchable for Exercise {}
