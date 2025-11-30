package com.moneyfarm.sections.thematics.fragments.portfolioSelector.interactors;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.core.interactors.AbsUseCase;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.ModelPortfolioEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioEntity;
import com.moneyfarm.domain.repository.PortfolioRecommendationRepository;
import com.moneyfarm.sections.thematics.fragments.portfolioSelector.models.PortfolioAdditionalInformation;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AdditionalInformationUseCase.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\"\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0096@¢\u0006\u0002\u0010\fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/interactors/AdditionalInformationUseCase;", "Lcom/moneyfarm/core/interactors/AbsUseCase;", "Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/interactors/AdditionalInformationUseCase$Input;", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/models/PortfolioAdditionalInformation;", "portfolioRecommendationRepository", "Lcom/moneyfarm/domain/repository/PortfolioRecommendationRepository;", "<init>", "(Lcom/moneyfarm/domain/repository/PortfolioRecommendationRepository;)V", "execute", "input", "(Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/interactors/AdditionalInformationUseCase$Input;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Input", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class AdditionalInformationUseCase extends AbsUseCase<Input, Either<? extends MfErrorEntity, ? extends PortfolioAdditionalInformation>> {
    public static final int $stable = 8;
    private final PortfolioRecommendationRepository portfolioRecommendationRepository;

    @Override // com.moneyfarm.core.interactors.AbsUseCase
    public /* bridge */ /* synthetic */ Object execute(Input input, Continuation<? super Either<? extends MfErrorEntity, ? extends PortfolioAdditionalInformation>> continuation) {
        return execute2(input, (Continuation<? super Either<? extends MfErrorEntity, PortfolioAdditionalInformation>>) continuation);
    }

    public AdditionalInformationUseCase(PortfolioRecommendationRepository portfolioRecommendationRepository) {
        Intrinsics.checkNotNullParameter(portfolioRecommendationRepository, "portfolioRecommendationRepository");
        this.portfolioRecommendationRepository = portfolioRecommendationRepository;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:1|(2:3|(13:5|6|(1:(1:(1:(7:11|12|13|14|15|16|(2:18|19)(2:21|(2:23|24)(2:25|26)))(2:38|39))(9:40|41|42|43|44|(1:46)(1:51)|47|(4:50|15|16|(0)(0))|49))(4:52|53|54|55))(5:78|79|80|(1:82)|49)|56|57|58|59|(1:61)(1:69)|62|63|64|(5:66|44|(0)(0)|47|(0))|49))|88|6|(0)(0)|56|57|58|59|(0)(0)|62|63|64|(0)|49|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0217, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0218, code lost:
    
        r12 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0212, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0213, code lost:
    
        r12 = r17;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01a5 A[Catch: all -> 0x0092, RaiseCancellationException -> 0x0096, TryCatch #7 {RaiseCancellationException -> 0x0096, all -> 0x0092, blocks: (B:15:0x01e1, B:42:0x0088, B:44:0x0184, B:47:0x01a9, B:51:0x01a5), top: B:41:0x0088 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x013a A[Catch: all -> 0x0212, RaiseCancellationException -> 0x0217, TryCatch #8 {RaiseCancellationException -> 0x0217, all -> 0x0212, blocks: (B:59:0x0131, B:62:0x013e, B:69:0x013a), top: B:58:0x0131 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* renamed from: execute, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object execute2(Input input, Continuation<? super Either<? extends MfErrorEntity, PortfolioAdditionalInformation>> continuation) {
        AdditionalInformationUseCase$execute$1 additionalInformationUseCase$execute$1;
        Object coroutine_suspended;
        int i;
        DefaultRaise defaultRaise;
        DefaultRaise defaultRaise2;
        int i2;
        int i3;
        int i4;
        Input input2;
        DefaultRaise defaultRaise3;
        Raise raise;
        int i5;
        Object projectedValues;
        int i6;
        int i7;
        int i8;
        int i9;
        Raise raise2;
        Raise raise3;
        DefaultRaise defaultRaise4;
        double d;
        ModelPortfolioEntity modelPortfolioEntity;
        ModelPortfolioEntity.ExpectedPerformances expectedPerformances;
        Object projectedValues2;
        ModelPortfolioEntity.ExpectedPerformances expectedPerformances2;
        ModelPortfolioEntity modelPortfolioEntity2;
        Raise raise4;
        Either left;
        if (continuation instanceof AdditionalInformationUseCase$execute$1) {
            additionalInformationUseCase$execute$1 = (AdditionalInformationUseCase$execute$1) continuation;
            if ((additionalInformationUseCase$execute$1.label & Integer.MIN_VALUE) != 0) {
                additionalInformationUseCase$execute$1.label -= Integer.MIN_VALUE;
                AdditionalInformationUseCase$execute$1 additionalInformationUseCase$execute$12 = additionalInformationUseCase$execute$1;
                Object obj = additionalInformationUseCase$execute$12.result;
                coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = additionalInformationUseCase$execute$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    DefaultRaise defaultRaise5 = new DefaultRaise(false);
                    try {
                        defaultRaise2 = defaultRaise5;
                        PortfolioRecommendationRepository portfolioRecommendationRepository = this.portfolioRecommendationRepository;
                        String modelPortfolioId = input.getModelPortfolioId();
                        PlatformEntity platform = input.getPlatform();
                        additionalInformationUseCase$execute$12.L$0 = input;
                        additionalInformationUseCase$execute$12.L$1 = defaultRaise5;
                        additionalInformationUseCase$execute$12.L$2 = defaultRaise2;
                        additionalInformationUseCase$execute$12.L$3 = defaultRaise2;
                        additionalInformationUseCase$execute$12.I$0 = 0;
                        additionalInformationUseCase$execute$12.I$1 = 0;
                        additionalInformationUseCase$execute$12.I$2 = 0;
                        additionalInformationUseCase$execute$12.I$3 = 0;
                        additionalInformationUseCase$execute$12.label = 1;
                        Object modelPortfolio = portfolioRecommendationRepository.getModelPortfolio(modelPortfolioId, platform, additionalInformationUseCase$execute$12);
                        if (modelPortfolio != coroutine_suspended) {
                            i2 = 0;
                            i3 = 0;
                            i4 = 0;
                            input2 = input;
                            defaultRaise3 = defaultRaise5;
                            obj = modelPortfolio;
                            raise = defaultRaise2;
                            i5 = 0;
                        }
                        return coroutine_suspended;
                    } catch (RaiseCancellationException e) {
                        e = e;
                        defaultRaise = defaultRaise5;
                        defaultRaise.complete();
                        left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                        if (left instanceof Either.Right) {
                        }
                    } catch (Throwable th) {
                        th = th;
                        defaultRaise = defaultRaise5;
                        defaultRaise.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            double d2 = additionalInformationUseCase$execute$12.D$0;
                            int i10 = additionalInformationUseCase$execute$12.I$3;
                            int i11 = additionalInformationUseCase$execute$12.I$2;
                            int i12 = additionalInformationUseCase$execute$12.I$1;
                            int i13 = additionalInformationUseCase$execute$12.I$0;
                            ModelPortfolioEntity.ExpectedPerformances expectedPerformances3 = (ModelPortfolioEntity.ExpectedPerformances) additionalInformationUseCase$execute$12.L$5;
                            ModelPortfolioEntity modelPortfolioEntity3 = (ModelPortfolioEntity) additionalInformationUseCase$execute$12.L$4;
                            raise4 = (Raise) additionalInformationUseCase$execute$12.L$3;
                            defaultRaise = (DefaultRaise) additionalInformationUseCase$execute$12.L$1;
                            Input input3 = (Input) additionalInformationUseCase$execute$12.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                expectedPerformances2 = expectedPerformances3;
                                defaultRaise4 = defaultRaise;
                                input2 = input3;
                                modelPortfolioEntity2 = modelPortfolioEntity3;
                                PortfolioAdditionalInformation portfolioAdditionalInformation = new PortfolioAdditionalInformation(input2.getPortfolio().getMarketValue().doubleValue(), input2.getPortfolio().getNetContribution().doubleValue(), modelPortfolioEntity2, expectedPerformances2, (ModelPortfolioEntity.ExpectedPerformances) raise4.bind((Either) obj));
                                defaultRaise4.complete();
                                left = new Either.Right(portfolioAdditionalInformation);
                            } catch (RaiseCancellationException e2) {
                                e = e2;
                                defaultRaise.complete();
                                left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                                if (left instanceof Either.Right) {
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                defaultRaise.complete();
                                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                            }
                            if (left instanceof Either.Right) {
                                return new Either.Right((PortfolioAdditionalInformation) ((Either.Right) left).getValue());
                            }
                            if (left instanceof Either.Left) {
                                return new Either.Left((MfErrorEntity) ((Either.Left) left).getValue());
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        d = additionalInformationUseCase$execute$12.D$0;
                        i6 = additionalInformationUseCase$execute$12.I$3;
                        i8 = additionalInformationUseCase$execute$12.I$2;
                        i9 = additionalInformationUseCase$execute$12.I$1;
                        i7 = additionalInformationUseCase$execute$12.I$0;
                        modelPortfolioEntity = (ModelPortfolioEntity) additionalInformationUseCase$execute$12.L$4;
                        Raise raise5 = (Raise) additionalInformationUseCase$execute$12.L$3;
                        raise3 = (Raise) additionalInformationUseCase$execute$12.L$2;
                        defaultRaise4 = (DefaultRaise) additionalInformationUseCase$execute$12.L$1;
                        Input input4 = (Input) additionalInformationUseCase$execute$12.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            input2 = input4;
                            raise2 = raise5;
                            expectedPerformances = (ModelPortfolioEntity.ExpectedPerformances) raise2.bind((Either) obj);
                            PortfolioRecommendationRepository portfolioRecommendationRepository2 = this.portfolioRecommendationRepository;
                            String modelPortfolioId2 = input2.getModelPortfolioId();
                            Double boxDouble = Boxing.boxDouble(d);
                            int monthlyContributions = (int) input2.getMonthlyContributions();
                            Integer boxInt = monthlyContributions != 0 ? null : Boxing.boxInt(monthlyContributions);
                            PlatformEntity platform2 = input2.getPlatform();
                            additionalInformationUseCase$execute$12.L$0 = input2;
                            additionalInformationUseCase$execute$12.L$1 = defaultRaise4;
                            additionalInformationUseCase$execute$12.L$2 = SpillingKt.nullOutSpilledVariable(raise3);
                            additionalInformationUseCase$execute$12.L$3 = raise3;
                            additionalInformationUseCase$execute$12.L$4 = modelPortfolioEntity;
                            additionalInformationUseCase$execute$12.L$5 = expectedPerformances;
                            additionalInformationUseCase$execute$12.I$0 = i7;
                            additionalInformationUseCase$execute$12.I$1 = i9;
                            additionalInformationUseCase$execute$12.I$2 = i8;
                            additionalInformationUseCase$execute$12.I$3 = i6;
                            additionalInformationUseCase$execute$12.D$0 = d;
                            additionalInformationUseCase$execute$12.label = 3;
                            projectedValues2 = portfolioRecommendationRepository2.getProjectedValues(modelPortfolioId2, 10, boxDouble, boxInt, platform2, additionalInformationUseCase$execute$12);
                        } catch (RaiseCancellationException e3) {
                            e = e3;
                            defaultRaise = defaultRaise4;
                            defaultRaise.complete();
                            left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                            if (left instanceof Either.Right) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            defaultRaise = defaultRaise4;
                            defaultRaise.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                        if (projectedValues2 != coroutine_suspended) {
                            expectedPerformances2 = expectedPerformances;
                            obj = projectedValues2;
                            modelPortfolioEntity2 = modelPortfolioEntity;
                            raise4 = raise3;
                            PortfolioAdditionalInformation portfolioAdditionalInformation2 = new PortfolioAdditionalInformation(input2.getPortfolio().getMarketValue().doubleValue(), input2.getPortfolio().getNetContribution().doubleValue(), modelPortfolioEntity2, expectedPerformances2, (ModelPortfolioEntity.ExpectedPerformances) raise4.bind((Either) obj));
                            defaultRaise4.complete();
                            left = new Either.Right(portfolioAdditionalInformation2);
                            if (left instanceof Either.Right) {
                            }
                        }
                        return coroutine_suspended;
                    }
                    int i14 = additionalInformationUseCase$execute$12.I$3;
                    int i15 = additionalInformationUseCase$execute$12.I$2;
                    int i16 = additionalInformationUseCase$execute$12.I$1;
                    int i17 = additionalInformationUseCase$execute$12.I$0;
                    defaultRaise2 = (Raise) additionalInformationUseCase$execute$12.L$3;
                    Raise raise6 = (Raise) additionalInformationUseCase$execute$12.L$2;
                    defaultRaise3 = (DefaultRaise) additionalInformationUseCase$execute$12.L$1;
                    input2 = (Input) additionalInformationUseCase$execute$12.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        i3 = i15;
                        i4 = i16;
                        raise = raise6;
                        i2 = i14;
                        i5 = i17;
                    } catch (RaiseCancellationException e4) {
                        e = e4;
                        defaultRaise = defaultRaise3;
                        defaultRaise.complete();
                        left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                        if (left instanceof Either.Right) {
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        defaultRaise = defaultRaise3;
                        defaultRaise.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                }
                ModelPortfolioEntity modelPortfolioEntity4 = (ModelPortfolioEntity) defaultRaise2.bind((Either) obj);
                Raise raise7 = raise;
                double max = Math.max(input2.getPortfolio().getMarketValue().doubleValue(), input2.getInitialPortfolioValue());
                PortfolioRecommendationRepository portfolioRecommendationRepository3 = this.portfolioRecommendationRepository;
                String modelPortfolioId3 = input2.getPortfolio().getRecommendation().getModelPortfolioId();
                Double boxDouble2 = Boxing.boxDouble(max);
                DefaultRaise defaultRaise6 = defaultRaise3;
                int monthlyContributions2 = (int) input2.getMonthlyContributions();
                Integer boxInt2 = monthlyContributions2 != 0 ? null : Boxing.boxInt(monthlyContributions2);
                PlatformEntity platform3 = input2.getPlatform();
                additionalInformationUseCase$execute$12.L$0 = input2;
                defaultRaise3 = defaultRaise6;
                additionalInformationUseCase$execute$12.L$1 = defaultRaise3;
                additionalInformationUseCase$execute$12.L$2 = raise7;
                additionalInformationUseCase$execute$12.L$3 = raise7;
                additionalInformationUseCase$execute$12.L$4 = modelPortfolioEntity4;
                additionalInformationUseCase$execute$12.I$0 = i5;
                additionalInformationUseCase$execute$12.I$1 = i4;
                additionalInformationUseCase$execute$12.I$2 = i3;
                additionalInformationUseCase$execute$12.I$3 = i2;
                additionalInformationUseCase$execute$12.D$0 = max;
                additionalInformationUseCase$execute$12.label = 2;
                int i18 = i5;
                projectedValues = portfolioRecommendationRepository3.getProjectedValues(modelPortfolioId3, 10, boxDouble2, boxInt2, platform3, additionalInformationUseCase$execute$12);
                if (projectedValues != coroutine_suspended) {
                    i6 = i2;
                    i7 = i18;
                    i8 = i3;
                    i9 = i4;
                    raise2 = raise7;
                    raise3 = raise2;
                    obj = projectedValues;
                    defaultRaise4 = defaultRaise3;
                    d = max;
                    modelPortfolioEntity = modelPortfolioEntity4;
                    expectedPerformances = (ModelPortfolioEntity.ExpectedPerformances) raise2.bind((Either) obj);
                    PortfolioRecommendationRepository portfolioRecommendationRepository22 = this.portfolioRecommendationRepository;
                    String modelPortfolioId22 = input2.getModelPortfolioId();
                    Double boxDouble3 = Boxing.boxDouble(d);
                    int monthlyContributions3 = (int) input2.getMonthlyContributions();
                    if (monthlyContributions3 != 0) {
                    }
                    PlatformEntity platform22 = input2.getPlatform();
                    additionalInformationUseCase$execute$12.L$0 = input2;
                    additionalInformationUseCase$execute$12.L$1 = defaultRaise4;
                    additionalInformationUseCase$execute$12.L$2 = SpillingKt.nullOutSpilledVariable(raise3);
                    additionalInformationUseCase$execute$12.L$3 = raise3;
                    additionalInformationUseCase$execute$12.L$4 = modelPortfolioEntity;
                    additionalInformationUseCase$execute$12.L$5 = expectedPerformances;
                    additionalInformationUseCase$execute$12.I$0 = i7;
                    additionalInformationUseCase$execute$12.I$1 = i9;
                    additionalInformationUseCase$execute$12.I$2 = i8;
                    additionalInformationUseCase$execute$12.I$3 = i6;
                    additionalInformationUseCase$execute$12.D$0 = d;
                    additionalInformationUseCase$execute$12.label = 3;
                    projectedValues2 = portfolioRecommendationRepository22.getProjectedValues(modelPortfolioId22, 10, boxDouble3, boxInt, platform22, additionalInformationUseCase$execute$12);
                    if (projectedValues2 != coroutine_suspended) {
                    }
                }
                return coroutine_suspended;
            }
        }
        additionalInformationUseCase$execute$1 = new AdditionalInformationUseCase$execute$1(this, continuation);
        AdditionalInformationUseCase$execute$1 additionalInformationUseCase$execute$122 = additionalInformationUseCase$execute$1;
        Object obj2 = additionalInformationUseCase$execute$122.result;
        coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = additionalInformationUseCase$execute$122.label;
        if (i != 0) {
        }
        ModelPortfolioEntity modelPortfolioEntity42 = (ModelPortfolioEntity) defaultRaise2.bind((Either) obj2);
        Raise raise72 = raise;
        double max2 = Math.max(input2.getPortfolio().getMarketValue().doubleValue(), input2.getInitialPortfolioValue());
        PortfolioRecommendationRepository portfolioRecommendationRepository32 = this.portfolioRecommendationRepository;
        String modelPortfolioId32 = input2.getPortfolio().getRecommendation().getModelPortfolioId();
        Double boxDouble22 = Boxing.boxDouble(max2);
        DefaultRaise defaultRaise62 = defaultRaise3;
        int monthlyContributions22 = (int) input2.getMonthlyContributions();
        Integer boxInt22 = monthlyContributions22 != 0 ? null : Boxing.boxInt(monthlyContributions22);
        PlatformEntity platform32 = input2.getPlatform();
        additionalInformationUseCase$execute$122.L$0 = input2;
        defaultRaise3 = defaultRaise62;
        additionalInformationUseCase$execute$122.L$1 = defaultRaise3;
        additionalInformationUseCase$execute$122.L$2 = raise72;
        additionalInformationUseCase$execute$122.L$3 = raise72;
        additionalInformationUseCase$execute$122.L$4 = modelPortfolioEntity42;
        additionalInformationUseCase$execute$122.I$0 = i5;
        additionalInformationUseCase$execute$122.I$1 = i4;
        additionalInformationUseCase$execute$122.I$2 = i3;
        additionalInformationUseCase$execute$122.I$3 = i2;
        additionalInformationUseCase$execute$122.D$0 = max2;
        additionalInformationUseCase$execute$122.label = 2;
        int i182 = i5;
        projectedValues = portfolioRecommendationRepository32.getProjectedValues(modelPortfolioId32, 10, boxDouble22, boxInt22, platform32, additionalInformationUseCase$execute$122);
        if (projectedValues != coroutine_suspended) {
        }
        return coroutine_suspended;
    }

    /* compiled from: AdditionalInformationUseCase.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006\""}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/interactors/AdditionalInformationUseCase$Input;", "", "portfolio", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioEntity;", "modelPortfolioId", "", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "initialPortfolioValue", "", "monthlyContributions", "<init>", "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioEntity;Ljava/lang/String;Lcom/moneyfarm/domain/entities/PlatformEntity;DD)V", "getPortfolio", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioEntity;", "getModelPortfolioId", "()Ljava/lang/String;", "getPlatform", "()Lcom/moneyfarm/domain/entities/PlatformEntity;", "getInitialPortfolioValue", "()D", "getMonthlyContributions", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class Input {
        public static final int $stable = 8;
        private final double initialPortfolioValue;
        private final String modelPortfolioId;
        private final double monthlyContributions;
        private final PlatformEntity platform;
        private final PortfolioEntity portfolio;

        public static /* synthetic */ Input copy$default(Input input, PortfolioEntity portfolioEntity, String str, PlatformEntity platformEntity, double d, double d2, int i, Object obj) {
            if ((i & 1) != 0) {
                portfolioEntity = input.portfolio;
            }
            if ((i & 2) != 0) {
                str = input.modelPortfolioId;
            }
            if ((i & 4) != 0) {
                platformEntity = input.platform;
            }
            if ((i & 8) != 0) {
                d = input.initialPortfolioValue;
            }
            if ((i & 16) != 0) {
                d2 = input.monthlyContributions;
            }
            double d3 = d2;
            PlatformEntity platformEntity2 = platformEntity;
            return input.copy(portfolioEntity, str, platformEntity2, d, d3);
        }

        /* renamed from: component1, reason: from getter */
        public final PortfolioEntity getPortfolio() {
            return this.portfolio;
        }

        /* renamed from: component2, reason: from getter */
        public final String getModelPortfolioId() {
            return this.modelPortfolioId;
        }

        /* renamed from: component3, reason: from getter */
        public final PlatformEntity getPlatform() {
            return this.platform;
        }

        /* renamed from: component4, reason: from getter */
        public final double getInitialPortfolioValue() {
            return this.initialPortfolioValue;
        }

        /* renamed from: component5, reason: from getter */
        public final double getMonthlyContributions() {
            return this.monthlyContributions;
        }

        public final Input copy(PortfolioEntity portfolio, String modelPortfolioId, PlatformEntity platform, double initialPortfolioValue, double monthlyContributions) {
            Intrinsics.checkNotNullParameter(portfolio, "portfolio");
            Intrinsics.checkNotNullParameter(modelPortfolioId, "modelPortfolioId");
            Intrinsics.checkNotNullParameter(platform, "platform");
            return new Input(portfolio, modelPortfolioId, platform, initialPortfolioValue, monthlyContributions);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Input)) {
                return false;
            }
            Input input = (Input) other;
            return Intrinsics.areEqual(this.portfolio, input.portfolio) && Intrinsics.areEqual(this.modelPortfolioId, input.modelPortfolioId) && this.platform == input.platform && Double.compare(this.initialPortfolioValue, input.initialPortfolioValue) == 0 && Double.compare(this.monthlyContributions, input.monthlyContributions) == 0;
        }

        public int hashCode() {
            return (((((((this.portfolio.hashCode() * 31) + this.modelPortfolioId.hashCode()) * 31) + this.platform.hashCode()) * 31) + Double.hashCode(this.initialPortfolioValue)) * 31) + Double.hashCode(this.monthlyContributions);
        }

        public String toString() {
            return "Input(portfolio=" + this.portfolio + ", modelPortfolioId=" + this.modelPortfolioId + ", platform=" + this.platform + ", initialPortfolioValue=" + this.initialPortfolioValue + ", monthlyContributions=" + this.monthlyContributions + ")";
        }

        public Input(PortfolioEntity portfolio, String modelPortfolioId, PlatformEntity platform, double d, double d2) {
            Intrinsics.checkNotNullParameter(portfolio, "portfolio");
            Intrinsics.checkNotNullParameter(modelPortfolioId, "modelPortfolioId");
            Intrinsics.checkNotNullParameter(platform, "platform");
            this.portfolio = portfolio;
            this.modelPortfolioId = modelPortfolioId;
            this.platform = platform;
            this.initialPortfolioValue = d;
            this.monthlyContributions = d2;
        }

        public final double getInitialPortfolioValue() {
            return this.initialPortfolioValue;
        }

        public final String getModelPortfolioId() {
            return this.modelPortfolioId;
        }

        public final double getMonthlyContributions() {
            return this.monthlyContributions;
        }

        public final PlatformEntity getPlatform() {
            return this.platform;
        }

        public final PortfolioEntity getPortfolio() {
            return this.portfolio;
        }
    }
}
