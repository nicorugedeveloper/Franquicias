package co.com.franquicias.api;

import co.com.franquicias.validator.constants.Responses;
import co.com.franquicias.api.util.HandleException;
import co.com.franquicias.validator.utils.Logs;
import co.com.franquicias.validator.constants.LogMessages;
import co.com.franquicias.usecase.FranchiseUseCase;
import co.com.franquicias.validator.dto.FranchiseDto;
import co.com.franquicias.validator.engine.ValidatorEngine;
import co.com.franquicias.validator.mapper.FranchiseMapper;
import co.com.franquicias.validator.utils.ResponseBuilder;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
@Slf4j
public class FranchiseHandler {

    private final FranchiseUseCase useCase;

    private final ValidatorEngine validatorEngine;

    private final FranchiseMapper mapper;

    public Mono<ServerResponse> createFranchise(ServerRequest serverRequest) {
        Logs.getLogRequestData(serverRequest);
        return serverRequest.bodyToMono(FranchiseDto.class)
                .doOnNext(dto -> {
                    log.info(LogMessages.REQUEST_RECEIVED.getMessage(), dto.toString());
                    validatorEngine.validate(dto);
                })
                .map(mapper::toModel)
                .flatMap(model ->
                        useCase.saveFranchise(model)
                                .doOnSuccess(saved -> {
                                    Logs.getLogRequestData(serverRequest);
                                    log.info(LogMessages.FRANCHISE_SAVED.getMessage(), saved.toString());
                                })
                                .map(mapper::toDto)
                                .flatMap(dto ->
                                        ServerResponse.accepted()
                                                .contentType(MediaType.APPLICATION_JSON)
                                                .bodyValue(ResponseBuilder.buildSuccessResponse(dto, Responses.RESOURCE_CREATED.getMessage()))
                                )
                )
                .doOnError(error -> {
                    Logs.getLogRequestData(serverRequest);
                    log.error(LogMessages.FRANCHISE_ERROR.getMessage(), error.getMessage());
                })
                .doFinally(signalType -> Logs.clearLogRequestData())
                .onErrorResume(HandleException::handleException);
    }

    public Mono<ServerResponse> updateFranchise(ServerRequest serverRequest) {
        Logs.getLogRequestData(serverRequest);
        return serverRequest.bodyToMono(FranchiseDto.class)
                .doOnNext(dto -> {
                    log.info(LogMessages.REQUEST_RECEIVED.getMessage(), dto.toString());
                    validatorEngine.validateId(dto.getId());
                })
                .map(mapper::toModel)
                .flatMap(model ->
                        useCase.updateFranchise(model)
                                .doOnSuccess(saved -> {
                                    Logs.getLogRequestData(serverRequest);
                                    log.info(LogMessages.FRANCHISE_UPDATED.getMessage(), saved.toString());
                                })
                                .map(mapper::toDto)
                                .flatMap(dto ->
                                        ServerResponse.accepted()
                                                .contentType(MediaType.APPLICATION_JSON)
                                                .bodyValue(ResponseBuilder.buildSuccessResponse(dto, Responses.RESOURCE_UPDATED.getMessage()))
                                )
                )
                .doOnError(error -> {
                    Logs.getLogRequestData(serverRequest);
                    log.error(LogMessages.FRANCHISE_ERROR.getMessage(), error.getMessage());
                })
                .doFinally(signalType -> Logs.clearLogRequestData())
                .onErrorResume(HandleException::handleException);
    }

}