package com.moneyfarm.core.interactors.fees;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.fees.StaticFeesEntity;
import com.salesforce.marketingcloud.push.g;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: GetStaticFeesUseCase.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0002\u0018\u0019B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0086B¢\u0006\u0002\u0010\u0013J\"\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00152\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/core/interactors/fees/GetStaticFeesUseCase;", "", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "<init>", "(Lcom/moneyfarm/core/Datamanager;)V", "getDatamanager", "()Lcom/moneyfarm/core/Datamanager;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/core/interactors/fees/GetStaticFeesUseCase$State;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "invoke", "", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "(Lcom/moneyfarm/domain/entities/PlatformEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFees", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity;", "Companion", "State", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class GetStaticFeesUseCase {
    public static final int $stable;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final String JSON_VERSION = "v1";
    private static final String URL_GB;
    private static final String URL_IT;
    private final MutableStateFlow<State> _state;
    private final Datamanager datamanager;
    private final StateFlow<State> state;

    /* compiled from: GetStaticFeesUseCase.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PlatformEntity.values().length];
            try {
                iArr[PlatformEntity.GB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlatformEntity.IT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public GetStaticFeesUseCase(Datamanager datamanager) {
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        this.datamanager = datamanager;
        MutableStateFlow<State> MutableStateFlow = StateFlowKt.MutableStateFlow(State.Loading.INSTANCE);
        this._state = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final Datamanager getDatamanager() {
        return this.datamanager;
    }

    /* compiled from: GetStaticFeesUseCase.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0002R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\n\u0010\u0003\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u0003\u001a\u0004\b\u000f\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/core/interactors/fees/GetStaticFeesUseCase$Companion;", "", "<init>", "()V", "url", "", "version", "platform", "JSON_VERSION", "URL_GB", "getURL_GB$annotations", "getURL_GB", "()Ljava/lang/String;", "URL_IT", "getURL_IT$annotations", "getURL_IT", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getURL_GB$annotations() {
        }

        public static /* synthetic */ void getURL_IT$annotations() {
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String url(String version, String platform) {
            return "https://cdn.moneyfarm.com/static/fees/" + version + "/fees-" + platform + ".json";
        }

        public final String getURL_GB() {
            return GetStaticFeesUseCase.URL_GB;
        }

        public final String getURL_IT() {
            return GetStaticFeesUseCase.URL_IT;
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        $stable = 8;
        URL_GB = companion.url("v1", "gb");
        URL_IT = companion.url("v1", g.h);
    }

    /* compiled from: GetStaticFeesUseCase.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/core/interactors/fees/GetStaticFeesUseCase$State;", "", "Loading", "Error", "Success", "Lcom/moneyfarm/core/interactors/fees/GetStaticFeesUseCase$State$Error;", "Lcom/moneyfarm/core/interactors/fees/GetStaticFeesUseCase$State$Loading;", "Lcom/moneyfarm/core/interactors/fees/GetStaticFeesUseCase$State$Success;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public interface State {

        /* compiled from: GetStaticFeesUseCase.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/core/interactors/fees/GetStaticFeesUseCase$State$Loading;", "Lcom/moneyfarm/core/interactors/fees/GetStaticFeesUseCase$State;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Loading implements State {
            public static final int $stable = 0;
            public static final Loading INSTANCE = new Loading();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Loading)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 556342106;
            }

            public String toString() {
                return "Loading";
            }

            private Loading() {
            }
        }

        /* compiled from: GetStaticFeesUseCase.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/core/interactors/fees/GetStaticFeesUseCase$State$Error;", "Lcom/moneyfarm/core/interactors/fees/GetStaticFeesUseCase$State;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Error implements State {
            public static final int $stable = 0;
            public static final Error INSTANCE = new Error();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Error)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 21035942;
            }

            public String toString() {
                return "Error";
            }

            private Error() {
            }
        }

        /* compiled from: GetStaticFeesUseCase.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/core/interactors/fees/GetStaticFeesUseCase$State$Success;", "Lcom/moneyfarm/core/interactors/fees/GetStaticFeesUseCase$State;", "data", "Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity;)V", "getData", "()Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Success implements State {
            public static final int $stable = 8;
            private final StaticFeesEntity data;

            public static /* synthetic */ Success copy$default(Success success, StaticFeesEntity staticFeesEntity, int i, Object obj) {
                if ((i & 1) != 0) {
                    staticFeesEntity = success.data;
                }
                return success.copy(staticFeesEntity);
            }

            /* renamed from: component1, reason: from getter */
            public final StaticFeesEntity getData() {
                return this.data;
            }

            public final Success copy(StaticFeesEntity data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return new Success(data);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.areEqual(this.data, ((Success) other).data);
            }

            public int hashCode() {
                return this.data.hashCode();
            }

            public String toString() {
                return "Success(data=" + this.data + ")";
            }

            public Success(StaticFeesEntity data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.data = data;
            }

            public final StaticFeesEntity getData() {
                return this.data;
            }
        }
    }

    public final StateFlow<State> getState() {
        return this.state;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(PlatformEntity platformEntity, Continuation<? super Unit> continuation) {
        GetStaticFeesUseCase$invoke$1 getStaticFeesUseCase$invoke$1;
        int i;
        MutableStateFlow<State> mutableStateFlow;
        Either either;
        State.Error error;
        if (continuation instanceof GetStaticFeesUseCase$invoke$1) {
            getStaticFeesUseCase$invoke$1 = (GetStaticFeesUseCase$invoke$1) continuation;
            if ((getStaticFeesUseCase$invoke$1.label & Integer.MIN_VALUE) != 0) {
                getStaticFeesUseCase$invoke$1.label -= Integer.MIN_VALUE;
                Object obj = getStaticFeesUseCase$invoke$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = getStaticFeesUseCase$invoke$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    this._state.tryEmit(State.Loading.INSTANCE);
                    MutableStateFlow<State> mutableStateFlow2 = this._state;
                    getStaticFeesUseCase$invoke$1.L$0 = SpillingKt.nullOutSpilledVariable(platformEntity);
                    getStaticFeesUseCase$invoke$1.L$1 = mutableStateFlow2;
                    getStaticFeesUseCase$invoke$1.label = 1;
                    Object fees = getFees(platformEntity, getStaticFeesUseCase$invoke$1);
                    if (fees == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = fees;
                    mutableStateFlow = mutableStateFlow2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutableStateFlow = (MutableStateFlow) getStaticFeesUseCase$invoke$1.L$1;
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (!(either instanceof Either.Right)) {
                    error = new State.Success((StaticFeesEntity) ((Either.Right) either).getValue());
                } else if (either instanceof Either.Left) {
                    error = State.Error.INSTANCE;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                mutableStateFlow.tryEmit(error);
                return Unit.INSTANCE;
            }
        }
        getStaticFeesUseCase$invoke$1 = new GetStaticFeesUseCase$invoke$1(this, continuation);
        Object obj2 = getStaticFeesUseCase$invoke$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = getStaticFeesUseCase$invoke$1.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (!(either instanceof Either.Right)) {
        }
        mutableStateFlow.tryEmit(error);
        return Unit.INSTANCE;
    }

    public final Object getFees(PlatformEntity platformEntity, Continuation<? super Either<? extends MfErrorEntity, StaticFeesEntity>> continuation) {
        String str;
        Datamanager datamanager = this.datamanager;
        int i = WhenMappings.$EnumSwitchMapping$0[platformEntity.ordinal()];
        if (i == 1) {
            str = URL_GB;
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str = URL_IT;
        }
        return datamanager.getStaticFees(str, continuation);
    }
}
