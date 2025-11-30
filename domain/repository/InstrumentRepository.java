package com.moneyfarm.domain.repository;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.cache.CachePolicy;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.SortTypeEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.CorporateActionElectRequestEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.CorporateActionElectionOptionEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.CorporateActionEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.CorporateActionSortFieldEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.HistoryMarketPriceEntity;
import com.rudderstack.android.sdk.core.MessageType;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: InstrumentRepository.kt */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH¦@¢\u0006\u0002\u0010\nJZ\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u000e\u0010\u000e\u001a\n\u0018\u00010\u000fj\u0004\u0018\u0001`\u00102\u000e\u0010\u0011\u001a\n\u0018\u00010\u000fj\u0004\u0018\u0001`\u00102\u0006\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH¦@¢\u0006\u0002\u0010\u0013Jd\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u00032\u0006\u0010\u0017\u001a\u00020\u00072\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c2\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\fH¦@¢\u0006\u0002\u0010 J*\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00160\u00032\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\"J8\u0010#\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\f0\u00032\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010&J2\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020(0\u00032\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010)\u001a\u00020*H¦@¢\u0006\u0002\u0010+¨\u0006,À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/domain/repository/InstrumentRepository;", "", "getInstrumentDetails", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "id", "", "cachePolicy", "Lcom/moneyfarm/domain/cache/CachePolicy;", "(Ljava/lang/String;Lcom/moneyfarm/domain/cache/CachePolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSeriesOfHistoryMarketPrice", "", "Lcom/moneyfarm/domain/entities/portfolioInstrument/HistoryMarketPriceEntity;", "from", "", "Lcom/moneyfarm/domain/entities/DateTime;", TypedValues.TransitionType.S_TO, "frequency", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Lcom/moneyfarm/domain/cache/CachePolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCorporateActions", "Lcom/moneyfarm/domain/entities/PaginateEntity;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity;", "instrumentId", MessageType.PAGE, "", "pageSize", "sort", "Lcom/moneyfarm/domain/entities/SortTypeEntity;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionSortFieldEntity;", "statuses", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Status;", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/moneyfarm/domain/entities/SortTypeEntity;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCorporateAction", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "calculateElectionOptions", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionElectionOptionEntity;", "portfolioId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "electCorporateAction", "", "request", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionElectRequestEntity;", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionElectRequestEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface InstrumentRepository {
    Object calculateElectionOptions(String str, String str2, String str3, Continuation<? super Either<? extends MfErrorEntity, ? extends List<CorporateActionElectionOptionEntity>>> continuation);

    Object electCorporateAction(String str, String str2, CorporateActionElectRequestEntity corporateActionElectRequestEntity, Continuation<? super Either<? extends MfErrorEntity, Unit>> continuation);

    Object getCorporateAction(String str, String str2, Continuation<? super Either<? extends MfErrorEntity, CorporateActionEntity>> continuation);

    Object getCorporateActions(String str, Integer num, Integer num2, SortTypeEntity<CorporateActionSortFieldEntity> sortTypeEntity, List<? extends CorporateActionEntity.Status> list, Continuation<? super Either<? extends MfErrorEntity, PaginateEntity<CorporateActionEntity>>> continuation);

    Object getInstrumentDetails(String str, CachePolicy cachePolicy, Continuation<? super Either<? extends MfErrorEntity, DetailedInstrumentEntity>> continuation);

    Object getSeriesOfHistoryMarketPrice(String str, Long l, Long l2, String str2, CachePolicy cachePolicy, Continuation<? super Either<? extends MfErrorEntity, ? extends List<HistoryMarketPriceEntity>>> continuation);

    /* compiled from: InstrumentRepository.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object getInstrumentDetails$default(InstrumentRepository instrumentRepository, String str, CachePolicy cachePolicy, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getInstrumentDetails");
        }
        if ((i & 2) != 0) {
            cachePolicy = new CachePolicy.ExpireIn(30000L);
        }
        return instrumentRepository.getInstrumentDetails(str, cachePolicy, continuation);
    }

    static /* synthetic */ Object getSeriesOfHistoryMarketPrice$default(InstrumentRepository instrumentRepository, String str, Long l, Long l2, String str2, CachePolicy cachePolicy, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSeriesOfHistoryMarketPrice");
        }
        if ((i & 16) != 0) {
            cachePolicy = new CachePolicy.ExpireIn(30000L);
        }
        return instrumentRepository.getSeriesOfHistoryMarketPrice(str, l, l2, str2, cachePolicy, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object getCorporateActions$default(InstrumentRepository instrumentRepository, String str, Integer num, Integer num2, SortTypeEntity sortTypeEntity, List list, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCorporateActions");
        }
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            num2 = null;
        }
        if ((i & 8) != 0) {
            sortTypeEntity = null;
        }
        if ((i & 16) != 0) {
            list = null;
        }
        return instrumentRepository.getCorporateActions(str, num, num2, sortTypeEntity, list, continuation);
    }
}
