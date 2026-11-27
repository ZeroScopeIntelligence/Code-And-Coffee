use std::fs;

fn audit_config(contents: &str) -> Vec<String> {
    let mut findings = Vec::new();

    // TODO: Parse each non-empty, non-comment line as key=value.
    // TODO: Flag remote_login=true and debug_mode=true.
    // TODO: Record malformed lines as findings instead of panicking.

    let _ = contents;
    findings
}

fn main() {
    let path = "sample.conf";

    match fs::read_to_string(path) {
        Ok(contents) => {
            let findings = audit_config(&contents);
            if findings.is_empty() {
                println!("No baseline findings.");
            } else {
                println!("Security baseline findings:");
                for finding in findings {
                    println!("- {finding}");
                }
            }
        }
        Err(error) => eprintln!("Could not read {path}: {error}"),
    }
}
