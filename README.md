# Type-Safe Navigation in Compose
The goal of building this demo android app is to demonstrate the new type-safe navigation introduced in Jetpack Compose (v2.8.0+). This is a replacement to the traditional string-based route pattern and ensures compile-time safety.

#### Why replace string-based routes?
With string-based routes such as `profile/{id}`, we had to manually extract arguments passed to screens and cast them, which was error prone as we could easily try to cast a String argument to an Int and only realise when the app crashes at runtime.

#### The new approach
Instead of string-based routes, we now define type-based objects or data classes and annotate them with the `@Serializable` annotation. Additionally these objects and data classes can belong to a single sealed class to further streamline the navigation destinations in the project.

~
[Philipp Lackner - Type-Safe Navigation](https://www.youtube.com/watch?v=AIC_OFQ1r3k)