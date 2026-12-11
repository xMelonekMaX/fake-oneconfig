plugins {
    id("dev.kikugie.stonecutter")
}

stonecutter active "26.4-fabric"

stonecutter handlers {
    inherit("json5", "json")
}

stonecutter tasks {
    order("runClient")
}
