use laravel::db::Transaction;

pub async fn migrate(tx: &mut Transaction<'_>) -> laravel::Result<()> {
    tx.schema()
        .create("sets", |table| {
            table.id();
            table.big_integer("exercise_id");
            table.float("weight");
            table.integer("reps").nullable();
            table.big_integer("date").nullable();
        })
        .await
}
