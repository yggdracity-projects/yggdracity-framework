# <img src="framework-docs/yggdracity-framework.png" width="80" height="80">　Yggdracity Framework

Yggdracity Framework は、Spring Framework を基盤とした、Java エンタープライズアプリケーション向けのフレームワークです。

アプリケーション開発に共通する基盤機能を提供し、開発者が個々の業務要件に集中できる環境を整えます。また、各機能を独立したモジュールとして構成することで、必要な機能を選択して利用できる設計を目指しています。

## Features

- **共通基盤の提供**  
  Java エンタープライズアプリケーションの開発に必要な基盤機能を提供します。

- **モジュール化された設計**  
  機能ごとにモジュールを分離し、アプリケーションの要件に応じた柔軟な構成を可能にします。

- **Spring Framework との連携**  
  Spring Framework の機能を活用し、既存の Spring ベースの開発環境と連携できます。

- **拡張性を考慮した設計**  
  共通機能とアプリケーション固有の実装を分離し、機能の追加や変更に対応しやすい構成を目指しています。

## Modules

| Module | Description |
|---|---|
| `yggdracity-core` | フレームワークの中核となる共通機能を提供します。 |
| `yggdracity-context` | アプリケーションの実行コンテキストやサービスコンテキストに関する機能を提供します。 |
| `yggdracity-modules` | アプリケーションで利用するモジュールやコンポーネントを扱うための機能を提供します。 |
| `yggdracity-runtime` | アプリケーションの実行基盤に関する機能を提供します。 |
| `yggdracity-jdbc` | サービスごとのトランザクション動作を制御する機能を提供します。 |


## Requirements

- Java 21
- Spring Framework 7 系 / Spring Boot 4 系

## Getting Started

各モジュールの導入方法や設定方法については、プロジェクトのドキュメントを参照してください。

## Documentation

詳細な設計、各モジュールの機能、利用方法については、Yggdracity のドキュメントを参照してください。

## License

This project is licensed under the Apache License 2.0. See the [LICENSE](LICENSE) file for details.
