# Postamat — система работы с посылками
## Описание проекта

Проект реализует логику работы постамата, в котором посылки размещаются в ячейках по размеру и статусу.
Каждая ячейка может быть в рабочем состоянии или на обслуживании, а каждая посылка имеет габариты, вес и описание.

## Структура проекта
Модели (model)

Dimensions — габариты объектов (длина, ширина, высота) и метод проверки, помещается ли объект в другие размеры (checkFit)

Shipment — посылка с полями dimensions, weight, description

CellStatus — статус ячейки (WORK, AT_MAINTENANCE)

FitResult — результат проверки габаритов (FITS, TOO_LONG, TOO_WIDE, TOO_HIGH)

Сервис (service)

PostCell — ячейка постамата

Хранит размеры, статус и посылку

Методы: hasShipment(), canAcceptShipment(), putShipment(), extractShipment(), turnMaintenanceMode(), turnWorkingMode()

Postamat — массив ячеек

Методы: putShipment(), getShipment(), weightAllShipments()

## Особенности

Проверка размеров посылок через Dimensions.checkFit()

Постамат сам выбирает подходящую ячейку

Поддержка режима обслуживания ячеек

Подсчёт общего веса всех посылок

## Цель

Закрепить навыки работы с:

record (Shipment, Dimensions)

enum (CellStatus, FitResult)

классами с логикой (PostCell, Postamat)

BigDecimal для работы с весом