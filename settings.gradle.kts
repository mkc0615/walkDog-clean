rootProject.name = "walkdog-clean"

include(
    "domain",
    "application",
    "infrastructure:persistence",
    "infrastructure:messaging",
    "interfaces:restApi",
    "bootstrap"
)
