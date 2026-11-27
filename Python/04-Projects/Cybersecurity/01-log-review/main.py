from pathlib import Path

LOG_FILE = Path(__file__).with_name("sample.log")


def review_log(path: Path) -> None:
    # TODO: Check whether the file exists.
    # TODO: Read the file safely.
    # TODO: Count authentication failure and success events.
    # TODO: Print the number of reviewed lines and event counts.
    pass


if __name__ == "__main__":
    review_log(LOG_FILE)
