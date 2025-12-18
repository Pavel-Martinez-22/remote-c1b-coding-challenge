# Yet Another Coding Test

As you wade your way through making a career out of programming, you have surely come across your fair share of coding tests/challenges.
Alas, here is another one presented to you as you look to continue your journey down this path.

## Git - ting Started

First off, to help ensure the sanity of the maintainers of this challenge, and to prevent this repository from growing unabated, *Do Not* submit pull requests directly to this repository, or fork this repository as that will encourage creating a PR.

Instead, we'll get to know that you have a basic familiarity with one of our main collaboration tools, `Git`.

To properly complete and submit this challenge, lets start with the steps below:
1. Create an empty repository in the public git service of your choice (GitHub, GitLab, BitBucket)
2. Clone this repository to your machine
3. Reset the remote origin to your newly created repository
4. Push the main branch up to your repo
5. Complete the tasks below
6. Ensure [@themacjedi](https://github.com/themacjedi), [@kmags314](https://github.com/kmags314), [@fireprone](https://github.com/fireprone), and [@cmolisee](https://github.com/cmolisee) have access to the repo and are reviewers for each pull request

If you were unable to complete any of the steps due to an error to the effect of "git doesn't exist", follow the instructions in the [Git SCM docs](https://git-scm.com/docs) to install [Git](https://git-scm.com/) and try again.

If you are reading the instructions and are struggling with or unfamiliar with Git follow the instructions in the [Git SCM docs](https://git-scm.com/docs) to install [Git](https://git-scm.com/), then try again.

## Environmental Needs

To ensure your environment, your local machine and not the trees, is set up to complete this test, you need at least the following installed:
* The [JDK](https://en.wikipedia.org/wiki/Java_Development_Kit), at least [JDK major version 17](https://www.oracle.com/java/technologies/downloads/#java17)
* The build tool [Maven](https://maven.apache.org/)
* The Javascript environment [Node.js](https://www.nodejs.org), major release 22
* Some Integrated Development Environment (IDE), such as [Visual Studio Code](https://code.visualstudio.com/), [IntelliJ IDEA](https://www.jetbrains.com/idea/), or [Eclipse](https://www.eclipse.org/). If you prefer using a terminal text editor like [Gnu Nano](https://www.nano-editor.org/) or [Vim](https://www.vim.org/), or even a plain text editor, then more power to you. We use Visual Studio Code in the office so going through this with it will give you a feel for it if you aren't already familiar

## The Tasks

### Task 1

While a lot of what we do involves writing code, we spend just as much time, if not more, reading it as well. This first task has you flexing those muscles.

> Provide a code review of the `main` branch

Create a PR from branch `feat_task1` that contains the following
1. An `md` file that answers the following
* What is done well?
* What would you change?
* Are there any code smells or problematic implementations?
2. An update that fixes at least on of the identified issues

### Task 2

Business requirement: As a user, on the games page I should be able to select a season from a range of seasons, so that the page is updated real time on update and I can view more than just the 2023 season games.

> Note: the free API only allows years 2021-2023 so restrict the selections to these years

> Make a PR implementing this request from `feat_date_range` to `main`

### Task 3

Technical Requirement: As noted in the API section README, the API this challenge integrates with has a very restrictive daily rate limit. Calls should be cached to prevent multiple calls being made to request the same data. If a query is not in cache then we should call through to the API.

> Make a PR implementing this request from `feat_cache` to `main`

### Task 4

This is your chance to flex your creative muscles. Review the [API Docs](https://api-sports.io/documentation/hockey/v1#tag/Games/operation/get-games) and create a new page with a feaure of your choice.

> Make a PR implementing this from `feat_custom` to `main`

## Unit Testing

This code base is already set up to run unit tests, which can be reviewed in each sections README, and has some unit testing implemented. However, untested code can be very testy and we want to ensure our code does what we intend. Bonus points for implementing unit testing within the tasks listed above.