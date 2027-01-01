FROM rust:1.101.0-bookworm AS builder

WORKDIR /usr/src/app

COPY Cargo.toml Cargo.lock ./

COPY ./src ./src
COPY ./database ./database

RUN cargo build --release

FROM debian:trixie-slim

WORKDIR /usr/src/app

# Copy the built binary from the previous stage
COPY --from=builder /usr/src/app/target/release/GymTracker .

CMD ["./GymTracker"]
