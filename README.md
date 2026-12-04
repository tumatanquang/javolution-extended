# Javolution Extended

> Lightweight, Extensible, High-Performance Java Library.

Based on the [Javolution 5.5.1](https://mvnrepository.com/artifact/javolution/javolution/5.5.1) source code, combined with [rawnet/javolution](https://github.com/rawnet/javolution) and [Doug Lea's `util.concurrent` package in Release 1.3.4](https://gee.cs.oswego.edu/dl/classes/EDU/oswego/cs/dl/util/concurrent/intro.html).

Since version **5.4**, upstream Javolution has marked most `public` classes and methods as `final`, preventing overriding. This project removes those restrictions and continues to develop and extend the library.

## Changelog:

See [CHANGELOG.md](CHANGELOG.md).

## Suggestions for use:

* `ArrayList` can be replaced with `FastTable`.
* `LinkedList` can be replaced with `FastList`.
* To initialize a `FastTable` / `FastList`:

```java
FastTable table = new FastTable();
FastList list = new FastList();
// or:
FastCollection table = new FastTable();
FastCollection list = new FastList();
```

## How to build:

This project supports building with [Apache Ant™](https://ant.apache.org/bindownload.cgi) and [Apache Maven](https://maven.apache.org/download.cgi); please refer to the official websites for system requirements. Legacy targets (`j2me`, `1.4`, `1.5`, `1.6`) use Java 5 or Java 6 via `-Djavac.executable` and `-Djavadoc.executable` (see `compile.bat` / `compile.sh`), while `ant ecj` and ambient JDK 8+ builds use ECJ or the current JDK's `javac` and `javadoc`; see the [`build.xml`](https://github.com/tumatanquang/javolution-extended/blob/main/build.xml) file for details.

## License:

* **Javolution Extended** (distribution and additions after Javolution `5.5.1`): GNU Affero General Public License v3.0 or later (`AGPL-3.0-or-later`), see [LICENSE](LICENSE).
* **Upstream Javolution 5.5.1 sources**: BSD 2-Clause License, see [www/LICENSE.txt](www/LICENSE.txt).
* **Doug Lea's `util.concurrent` 1.3.4** (`javolution.util.concurrent.*`): Public Domain.