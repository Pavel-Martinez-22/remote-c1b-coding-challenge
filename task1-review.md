#Task 1 - Code Review

##What is done well?
-Folder structure was clean and easy to navigate.
-When inspecting the routes.tsx, I found the code to have a good modular design, easy to scale, easy to follow the logic.
-When inspecting home.tsx I found it to have good semantic structure.

##What would you change?
-When inspecting the games.tsx I found that there is not an alt attribute in the opening img tags, this hinder accessibility for some users.
-When creating Restful API design, the path to the resource should not be a verb rather it should be a noun. In this situation list acting as a verb it describes the action of itemizing.

##Are there any code smells or problematic implementations?
-When inspecting the games.tsx I found Fragment to be imported and not used, this can be problematic because it reduces clarity in the code. It provides unnecessary clutter, and more importantly as a code reviewer I am wondering if something is missing or if code corrections or cleanup was not done correctly.
-When inspecting the games.tsx I found using index as a key could become problematic because it cannot reliably track since it does not provide a unique identifier.

##An update that fixes at least on of the identified issues.
-Updates accessibility on image elements by adding an alt attribute.
-Removed list from the games endpoint
