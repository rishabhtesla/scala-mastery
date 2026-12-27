# Solution Notes

Define `trait Render[A]` and a `given` instance near the type or output module. The extension delegates to the requested given. Keep multiple format instances in explicit namespaces to avoid ambiguous implicit search.
