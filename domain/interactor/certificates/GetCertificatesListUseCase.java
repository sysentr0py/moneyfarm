package com.moneyfarm.domain.interactor.certificates;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentEntity;
import com.moneyfarm.domain.repository.InstrumentRepository;
import com.moneyfarm.domain.repository.TradingRepository;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GetCertificatesListUseCase.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000f0\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0086B¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/domain/interactor/certificates/GetCertificatesListUseCase;", "", "tradingRepository", "Lcom/moneyfarm/domain/repository/TradingRepository;", "instrumentsRepository", "Lcom/moneyfarm/domain/repository/InstrumentRepository;", "<init>", "(Lcom/moneyfarm/domain/repository/TradingRepository;Lcom/moneyfarm/domain/repository/InstrumentRepository;)V", "issuanceFilter", "Lkotlin/Function1;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "", "invoke", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "", "productId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class GetCertificatesListUseCase {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int PAGE_SIZE = 1000;

    @Deprecated
    public static final int STARTING_PAGE = 0;
    private final InstrumentRepository instrumentsRepository;
    private final Function1<DetailedInstrumentEntity, Boolean> issuanceFilter;
    private final TradingRepository tradingRepository;

    public GetCertificatesListUseCase(TradingRepository tradingRepository, InstrumentRepository instrumentsRepository) {
        Intrinsics.checkNotNullParameter(tradingRepository, "tradingRepository");
        Intrinsics.checkNotNullParameter(instrumentsRepository, "instrumentsRepository");
        this.tradingRepository = tradingRepository;
        this.instrumentsRepository = instrumentsRepository;
        this.issuanceFilter = new Function1() { // from class: com.moneyfarm.domain.interactor.certificates.GetCertificatesListUseCase$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean issuanceFilter$lambda$0;
                issuanceFilter$lambda$0 = GetCertificatesListUseCase.issuanceFilter$lambda$0((DetailedInstrumentEntity) obj);
                return Boolean.valueOf(issuanceFilter$lambda$0);
            }
        };
    }

    /* compiled from: GetCertificatesListUseCase.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/domain/interactor/certificates/GetCertificatesListUseCase$Companion;", "", "<init>", "()V", "PAGE_SIZE", "", "STARTING_PAGE", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean issuanceFilter$lambda$0(DetailedInstrumentEntity instrument) {
        Intrinsics.checkNotNullParameter(instrument, "instrument");
        DetailedInstrumentEntity.Detail details = instrument.getDetails();
        if (details instanceof DetailedInstrumentEntity.Detail.Bond) {
            return ((DetailedInstrumentEntity.Detail.Bond) details).isPurchasable();
        }
        if ((details instanceof DetailedInstrumentEntity.Detail.Certificate) || (details instanceof DetailedInstrumentEntity.Detail.Etp) || (details instanceof DetailedInstrumentEntity.Detail.MutualFunds) || (details instanceof DetailedInstrumentEntity.Detail.Stock) || Intrinsics.areEqual(details, DetailedInstrumentEntity.Detail.Unknown.INSTANCE)) {
            return true;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:1|(4:(2:3|(10:5|6|7|(1:(1:(10:11|12|13|14|15|16|17|18|19|(3:21|(8:25|14|15|16|17|18|19|(5:26|(4:29|(3:31|32|33)(1:35)|34|27)|36|37|38)(0))|23)(0))(2:48|49))(3:50|51|52))(5:55|56|57|(1:59)|23)|53|54|17|18|19|(0)(0)))|18|19|(0)(0))|68|6|7|(0)(0)|53|54|17|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00b9, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00ba, code lost:
    
        r9 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00b6, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x014c A[Catch: all -> 0x0219, RaiseCancellationException -> 0x021d, TRY_LEAVE, TryCatch #4 {RaiseCancellationException -> 0x021d, all -> 0x0219, blocks: (B:19:0x0146, B:21:0x014c, B:26:0x01e1, B:27:0x01f2, B:29:0x01f8, B:32:0x0208, B:37:0x020c), top: B:18:0x0146 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01e1 A[Catch: all -> 0x0219, RaiseCancellationException -> 0x021d, TRY_ENTER, TryCatch #4 {RaiseCancellationException -> 0x021d, all -> 0x0219, blocks: (B:19:0x0146, B:21:0x014c, B:26:0x01e1, B:27:0x01f2, B:29:0x01f8, B:32:0x0208, B:37:0x020c), top: B:18:0x0146 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r6v10, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x01b3 -> B:14:0x007d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(String str, Continuation<? super Either<? extends MfErrorEntity, ? extends List<DetailedInstrumentEntity>>> continuation) {
        GetCertificatesListUseCase$invoke$1 getCertificatesListUseCase$invoke$1;
        int i;
        DefaultRaise defaultRaise;
        DefaultRaise defaultRaise2;
        DefaultRaise defaultRaise3;
        Object tradingOrderInstrument$default;
        String str2;
        Raise raise;
        int i2;
        int i3;
        int i4;
        int i5;
        Iterator it;
        PaginateEntity paginateEntity;
        String str3;
        Object obj;
        Object obj2;
        ArrayList arrayList;
        int i6;
        Raise raise2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        try {
            if (continuation instanceof GetCertificatesListUseCase$invoke$1) {
                getCertificatesListUseCase$invoke$1 = (GetCertificatesListUseCase$invoke$1) continuation;
                if ((getCertificatesListUseCase$invoke$1.label & Integer.MIN_VALUE) != 0) {
                    getCertificatesListUseCase$invoke$1.label -= Integer.MIN_VALUE;
                    GetCertificatesListUseCase$invoke$1 getCertificatesListUseCase$invoke$12 = getCertificatesListUseCase$invoke$1;
                    Object obj3 = getCertificatesListUseCase$invoke$12.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = getCertificatesListUseCase$invoke$12.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj3);
                        DefaultRaise defaultRaise4 = new DefaultRaise(false);
                        try {
                            defaultRaise3 = defaultRaise4;
                            TradingRepository tradingRepository = this.tradingRepository;
                            List listOf = CollectionsKt.listOf((Object[]) new AssetTypeEntity[]{AssetTypeEntity.CERTIFICATE, AssetTypeEntity.BOND});
                            Integer boxInt = Boxing.boxInt(0);
                            Integer boxInt2 = Boxing.boxInt(1000);
                            getCertificatesListUseCase$invoke$12.L$0 = SpillingKt.nullOutSpilledVariable(str);
                            getCertificatesListUseCase$invoke$12.L$1 = defaultRaise4;
                            getCertificatesListUseCase$invoke$12.L$2 = defaultRaise3;
                            getCertificatesListUseCase$invoke$12.L$3 = defaultRaise3;
                            getCertificatesListUseCase$invoke$12.I$0 = 0;
                            getCertificatesListUseCase$invoke$12.I$1 = 0;
                            getCertificatesListUseCase$invoke$12.I$2 = 0;
                            getCertificatesListUseCase$invoke$12.I$3 = 0;
                            getCertificatesListUseCase$invoke$12.label = 1;
                            tradingOrderInstrument$default = TradingRepository.getTradingOrderInstrument$default(tradingRepository, str, null, boxInt, boxInt2, null, listOf, null, getCertificatesListUseCase$invoke$12, 64, null);
                            if (tradingOrderInstrument$default != coroutine_suspended) {
                                str2 = str;
                                defaultRaise2 = defaultRaise4;
                                raise = defaultRaise3;
                                i2 = 0;
                                i3 = 0;
                                i4 = 0;
                                i5 = 0;
                            }
                            return coroutine_suspended;
                        } catch (RaiseCancellationException e) {
                            e = e;
                            defaultRaise = defaultRaise4;
                            defaultRaise.complete();
                            return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                        } catch (Throwable th) {
                            th = th;
                            defaultRaise2 = defaultRaise4;
                            defaultRaise2.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                    }
                    if (i == 1) {
                        int i12 = getCertificatesListUseCase$invoke$12.I$3;
                        int i13 = getCertificatesListUseCase$invoke$12.I$2;
                        int i14 = getCertificatesListUseCase$invoke$12.I$1;
                        int i15 = getCertificatesListUseCase$invoke$12.I$0;
                        ?? r6 = (Raise) getCertificatesListUseCase$invoke$12.L$3;
                        raise = (Raise) getCertificatesListUseCase$invoke$12.L$2;
                        defaultRaise2 = (DefaultRaise) getCertificatesListUseCase$invoke$12.L$1;
                        str2 = (String) getCertificatesListUseCase$invoke$12.L$0;
                        ResultKt.throwOnFailure(obj3);
                        defaultRaise3 = r6;
                        i5 = i15;
                        i4 = i14;
                        i3 = i13;
                        i2 = i12;
                        tradingOrderInstrument$default = obj3;
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i16 = getCertificatesListUseCase$invoke$12.I$6;
                        i11 = getCertificatesListUseCase$invoke$12.I$5;
                        i9 = getCertificatesListUseCase$invoke$12.I$4;
                        i10 = getCertificatesListUseCase$invoke$12.I$3;
                        i7 = getCertificatesListUseCase$invoke$12.I$2;
                        i8 = getCertificatesListUseCase$invoke$12.I$1;
                        i6 = getCertificatesListUseCase$invoke$12.I$0;
                        Raise raise3 = (Raise) getCertificatesListUseCase$invoke$12.L$11;
                        Object obj4 = getCertificatesListUseCase$invoke$12.L$9;
                        Iterator it2 = (Iterator) getCertificatesListUseCase$invoke$12.L$8;
                        ?? r12 = (Collection) getCertificatesListUseCase$invoke$12.L$7;
                        PaginateEntity paginateEntity2 = (PaginateEntity) getCertificatesListUseCase$invoke$12.L$6;
                        Collection collection = (Collection) getCertificatesListUseCase$invoke$12.L$5;
                        Object obj5 = (Iterable) getCertificatesListUseCase$invoke$12.L$4;
                        Object obj6 = obj3;
                        obj = (Iterable) getCertificatesListUseCase$invoke$12.L$3;
                        Raise raise4 = (Raise) getCertificatesListUseCase$invoke$12.L$2;
                        defaultRaise2 = (DefaultRaise) getCertificatesListUseCase$invoke$12.L$1;
                        String str4 = (String) getCertificatesListUseCase$invoke$12.L$0;
                        ResultKt.throwOnFailure(obj6);
                        String str5 = str4;
                        Object obj7 = obj5;
                        PaginateEntity paginateEntity3 = paginateEntity2;
                        arrayList = r12;
                        it = it2;
                        raise2 = raise3;
                        int i17 = i6;
                        int i18 = i8;
                        int i19 = i7;
                        int i20 = i10;
                        int i21 = i9;
                        int i22 = i11;
                        Object obj8 = obj;
                        collection.add((DetailedInstrumentEntity) raise2.bind((Either) obj6));
                        obj = obj8;
                        i11 = i22;
                        i9 = i21;
                        i10 = i20;
                        i7 = i19;
                        i8 = i18;
                        i6 = i17;
                        paginateEntity = paginateEntity3;
                        raise2 = raise4;
                        obj2 = obj7;
                        str3 = str5;
                        defaultRaise = defaultRaise2;
                        if (!it.hasNext()) {
                            Object next = it.next();
                            InstrumentEntity instrumentEntity = (InstrumentEntity) next;
                            str5 = str3;
                            InstrumentRepository instrumentRepository = this.instrumentsRepository;
                            String id = instrumentEntity.getId();
                            getCertificatesListUseCase$invoke$12.L$0 = SpillingKt.nullOutSpilledVariable(str5);
                            getCertificatesListUseCase$invoke$12.L$1 = defaultRaise;
                            getCertificatesListUseCase$invoke$12.L$2 = raise2;
                            getCertificatesListUseCase$invoke$12.L$3 = SpillingKt.nullOutSpilledVariable(obj);
                            getCertificatesListUseCase$invoke$12.L$4 = SpillingKt.nullOutSpilledVariable(obj2);
                            getCertificatesListUseCase$invoke$12.L$5 = arrayList;
                            getCertificatesListUseCase$invoke$12.L$6 = SpillingKt.nullOutSpilledVariable(paginateEntity);
                            getCertificatesListUseCase$invoke$12.L$7 = arrayList;
                            getCertificatesListUseCase$invoke$12.L$8 = it;
                            getCertificatesListUseCase$invoke$12.L$9 = SpillingKt.nullOutSpilledVariable(next);
                            getCertificatesListUseCase$invoke$12.L$10 = SpillingKt.nullOutSpilledVariable(instrumentEntity);
                            getCertificatesListUseCase$invoke$12.L$11 = raise2;
                            getCertificatesListUseCase$invoke$12.I$0 = i6;
                            getCertificatesListUseCase$invoke$12.I$1 = i8;
                            getCertificatesListUseCase$invoke$12.I$2 = i7;
                            getCertificatesListUseCase$invoke$12.I$3 = i10;
                            getCertificatesListUseCase$invoke$12.I$4 = i9;
                            getCertificatesListUseCase$invoke$12.I$5 = i11;
                            getCertificatesListUseCase$invoke$12.I$6 = 0;
                            getCertificatesListUseCase$invoke$12.label = 2;
                            GetCertificatesListUseCase$invoke$1 getCertificatesListUseCase$invoke$13 = getCertificatesListUseCase$invoke$12;
                            Object instrumentDetails$default = InstrumentRepository.getInstrumentDetails$default(instrumentRepository, id, null, getCertificatesListUseCase$invoke$13, 2, null);
                            if (instrumentDetails$default != coroutine_suspended) {
                                defaultRaise2 = defaultRaise;
                                raise4 = raise2;
                                obj6 = instrumentDetails$default;
                                getCertificatesListUseCase$invoke$12 = getCertificatesListUseCase$invoke$13;
                                obj7 = obj2;
                                paginateEntity3 = paginateEntity;
                                collection = arrayList;
                                int i172 = i6;
                                int i182 = i8;
                                int i192 = i7;
                                int i202 = i10;
                                int i212 = i9;
                                int i222 = i11;
                                Object obj82 = obj;
                                collection.add((DetailedInstrumentEntity) raise2.bind((Either) obj6));
                                obj = obj82;
                                i11 = i222;
                                i9 = i212;
                                i10 = i202;
                                i7 = i192;
                                i8 = i182;
                                i6 = i172;
                                paginateEntity = paginateEntity3;
                                raise2 = raise4;
                                obj2 = obj7;
                                str3 = str5;
                                defaultRaise = defaultRaise2;
                                if (!it.hasNext()) {
                                    Function1 function1 = this.issuanceFilter;
                                    ArrayList arrayList2 = new ArrayList();
                                    for (Object obj9 : arrayList) {
                                        if (((Boolean) function1.invoke(obj9)).booleanValue()) {
                                            arrayList2.add(obj9);
                                        }
                                    }
                                    defaultRaise.complete();
                                    return new Either.Right(arrayList2);
                                }
                            }
                            return coroutine_suspended;
                        }
                    }
                    PaginateEntity paginateEntity4 = (PaginateEntity) defaultRaise3.bind((Either) tradingOrderInstrument$default);
                    List items = paginateEntity4.getItems();
                    ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
                    it = items.iterator();
                    paginateEntity = paginateEntity4;
                    str3 = str2;
                    obj = items;
                    obj2 = obj;
                    arrayList = arrayList3;
                    i6 = i5;
                    raise2 = raise;
                    i7 = i3;
                    i8 = i4;
                    i9 = 0;
                    i10 = i2;
                    i11 = 0;
                    defaultRaise = defaultRaise2;
                    if (!it.hasNext()) {
                    }
                }
            }
            if (!it.hasNext()) {
            }
        } catch (RaiseCancellationException e2) {
            e = e2;
            defaultRaise.complete();
            return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
        } catch (Throwable th2) {
            th = th2;
            defaultRaise2 = defaultRaise;
            defaultRaise2.complete();
            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
        }
        getCertificatesListUseCase$invoke$1 = new GetCertificatesListUseCase$invoke$1(this, continuation);
        GetCertificatesListUseCase$invoke$1 getCertificatesListUseCase$invoke$122 = getCertificatesListUseCase$invoke$1;
        Object obj32 = getCertificatesListUseCase$invoke$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = getCertificatesListUseCase$invoke$122.label;
        if (i != 0) {
        }
        PaginateEntity paginateEntity42 = (PaginateEntity) defaultRaise3.bind((Either) tradingOrderInstrument$default);
        List items2 = paginateEntity42.getItems();
        ArrayList arrayList32 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items2, 10));
        it = items2.iterator();
        paginateEntity = paginateEntity42;
        str3 = str2;
        obj = items2;
        obj2 = obj;
        arrayList = arrayList32;
        i6 = i5;
        raise2 = raise;
        i7 = i3;
        i8 = i4;
        i9 = 0;
        i10 = i2;
        i11 = 0;
        defaultRaise = defaultRaise2;
    }
}
