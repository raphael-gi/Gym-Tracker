use laravel::{Result, http::Json};

use crate::models::set::Set;

pub async fn read() -> Result<Json<Vec<Set>>> {
    let sets = Set::all().await?;

    Ok(Json(sets))
}
