use laravel::routing::Router;

use crate::http::handlers::{exercises, sets};

pub fn routes(route: &mut Router) {
    route.get("/exercises", exercises::read);
    route.post("/exercises", exercises::store);
    route.patch("/exercises/{exercise}", exercises::update);
    route.delete("/exercises/{exercise}", exercises::delete);

    route.get("/sets", sets::read);
}
