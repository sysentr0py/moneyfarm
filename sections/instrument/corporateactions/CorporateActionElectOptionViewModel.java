package com.moneyfarm.sections.instrument.corporateactions;

import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.navigation.NavType;
import androidx.navigation.SavedStateHandleKt;
import com.moneyfarm.domain.entities.portfolioInstrument.CorporateActionElectionOptionEntity;
import com.moneyfarm.domain.repository.InstrumentRepository;
import com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsRoute;
import com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionScreenState;
import com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionViewModel;
import java.math.BigDecimal;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KType;
import kotlin.text.Regex;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.Json;

/* compiled from: CorporateActionElectOptionViewModel.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0010J\u0006\u0010#\u001a\u00020!R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015¨\u0006%"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionViewModel;", "Landroidx/lifecycle/ViewModel;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "instrumentRepository", "Lcom/moneyfarm/domain/repository/InstrumentRepository;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lcom/moneyfarm/domain/repository/InstrumentRepository;)V", "route", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$ElectOption;", "getRoute", "()Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$ElectOption;", "inputFieldRegex", "Lkotlin/text/Regex;", "inputFieldFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "uiStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionScreenState;", "getUiStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "sideEffectChannel", "Lkotlinx/coroutines/channels/Channel;", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionSideEffect;", "sideEffectFlow", "Lkotlinx/coroutines/flow/Flow;", "getSideEffectFlow", "()Lkotlinx/coroutines/flow/Flow;", "_isBusyFlow", "", "isBusyFlow", "updateInputFieldValue", "", "value", "elect", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class CorporateActionElectOptionViewModel extends ViewModel {
    private final MutableStateFlow<Boolean> _isBusyFlow;
    private final MutableStateFlow<String> inputFieldFlow;
    private final Regex inputFieldRegex;
    private final InstrumentRepository instrumentRepository;
    private final StateFlow<Boolean> isBusyFlow;
    private final CorporateActionDetailsRoute.ElectOption route;
    private final Channel<CorporateActionElectOptionSideEffect> sideEffectChannel;
    private final StateFlow<CorporateActionElectOptionScreenState> uiStateFlow;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public CorporateActionElectOptionViewModel(SavedStateHandle savedStateHandle, InstrumentRepository instrumentRepository) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(instrumentRepository, "instrumentRepository");
        this.instrumentRepository = instrumentRepository;
        KType typeOf = Reflection.typeOf(CorporateActionElectOptionUIModel.class);
        final Json.Companion companion = Json.INSTANCE;
        final boolean z = false;
        CorporateActionDetailsRoute.ElectOption electOption = (CorporateActionDetailsRoute.ElectOption) SavedStateHandleKt.toRoute(savedStateHandle, Reflection.getOrCreateKotlinClass(CorporateActionDetailsRoute.ElectOption.class), MapsKt.mapOf(TuplesKt.to(typeOf, new NavType<CorporateActionElectOptionUIModel>(z) { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionViewModel$special$$inlined$serializableType$default$1
            /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionUIModel] */
            @Override // androidx.navigation.NavType
            public CorporateActionElectOptionUIModel get(Bundle bundle, String key) {
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                Intrinsics.checkNotNullParameter(key, "key");
                String string = bundle.getString(key);
                if (string != null) {
                    return parseValue(string);
                }
                return null;
            }

            /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionUIModel] */
            @Override // androidx.navigation.NavType
            public CorporateActionElectOptionUIModel parseValue(String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                Json json = companion;
                json.getSerializersModule();
                return json.decodeFromString(CorporateActionElectOptionUIModel.INSTANCE.serializer(), value);
            }

            @Override // androidx.navigation.NavType
            public String serializeAsValue(CorporateActionElectOptionUIModel value) {
                Intrinsics.checkNotNullParameter(value, "value");
                Json json = companion;
                json.getSerializersModule();
                return json.encodeToString(CorporateActionElectOptionUIModel.INSTANCE.serializer(), value);
            }

            @Override // androidx.navigation.NavType
            public void put(Bundle bundle, String key, CorporateActionElectOptionUIModel value) {
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                bundle.putString(key, serializeAsValue(value));
            }
        })));
        this.route = electOption;
        this.inputFieldRegex = new Regex("^\\d*$");
        MutableStateFlow<String> MutableStateFlow = StateFlowKt.MutableStateFlow("");
        this.inputFieldFlow = MutableStateFlow;
        final MutableStateFlow<String> mutableStateFlow = MutableStateFlow;
        this.uiStateFlow = FlowKt.stateIn(new Flow<CorporateActionElectOptionScreenState>() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionViewModel$special$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* renamed from: com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionViewModel$special$$inlined$map$1$2, reason: invalid class name */
            /* loaded from: classes10.dex */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ CorporateActionElectOptionViewModel this$0;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                @DebugMetadata(c = "com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionViewModel$special$$inlined$map$1$2", f = "CorporateActionElectOptionViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                /* renamed from: com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
                /* loaded from: classes10.dex */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, CorporateActionElectOptionViewModel corporateActionElectOptionViewModel) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = corporateActionElectOptionViewModel;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    int i;
                    BigDecimal bigDecimal;
                    CorporateActionElectOptionViewModel.Companion companion;
                    String bigDecimal2;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                            Object obj2 = anonymousClass1.result;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            i = anonymousClass1.label;
                            if (i != 0) {
                                ResultKt.throwOnFailure(obj2);
                                FlowCollector flowCollector = this.$this_unsafeFlow;
                                String str = (String) obj;
                                try {
                                    bigDecimal = new BigDecimal(str);
                                } catch (NumberFormatException unused) {
                                    bigDecimal = null;
                                }
                                CorporateActionElectOptionUIModel option = this.this$0.getRoute().getOption();
                                if (bigDecimal != null && (bigDecimal2 = bigDecimal.toString()) != null) {
                                    str = bigDecimal2;
                                }
                                companion = CorporateActionElectOptionViewModel.Companion;
                                CorporateActionElectOptionScreenState corporateActionElectOptionScreenState = new CorporateActionElectOptionScreenState(option, str, bigDecimal, companion.computeValidationErrors(this.this$0.getRoute().getOption(), bigDecimal));
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                anonymousClass1.I$0 = 0;
                                anonymousClass1.label = 1;
                                if (flowCollector.emit(corporateActionElectOptionScreenState, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                if (i != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                int i2 = anonymousClass1.I$0;
                                Object obj3 = anonymousClass1.L$2;
                                Object obj4 = anonymousClass1.L$0;
                                ResultKt.throwOnFailure(obj2);
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    anonymousClass1 = new AnonymousClass1(continuation);
                    Object obj22 = anonymousClass1.result;
                    Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = anonymousClass1.label;
                    if (i != 0) {
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super CorporateActionElectOptionScreenState> flowCollector, Continuation continuation) {
                Object collect = Flow.this.collect(new AnonymousClass2(flowCollector, this), continuation);
                return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
            }
        }, ViewModelKt.getViewModelScope(this), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.INSTANCE, 0L, 0L, 3, null), new CorporateActionElectOptionScreenState(electOption.getOption(), "", null, SetsKt.emptySet()));
        this.sideEffectChannel = ChannelKt.Channel$default(0, null, null, 7, null);
        MutableStateFlow<Boolean> MutableStateFlow2 = StateFlowKt.MutableStateFlow(false);
        this._isBusyFlow = MutableStateFlow2;
        this.isBusyFlow = MutableStateFlow2;
    }

    public final CorporateActionDetailsRoute.ElectOption getRoute() {
        return this.route;
    }

    public final StateFlow<CorporateActionElectOptionScreenState> getUiStateFlow() {
        return this.uiStateFlow;
    }

    public final Flow<CorporateActionElectOptionSideEffect> getSideEffectFlow() {
        return FlowKt.receiveAsFlow(this.sideEffectChannel);
    }

    public final StateFlow<Boolean> isBusyFlow() {
        return this.isBusyFlow;
    }

    public final void updateInputFieldValue(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.inputFieldRegex.matches(value)) {
            this.inputFieldFlow.setValue(value);
        }
    }

    public final void elect() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CorporateActionElectOptionViewModel$elect$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CorporateActionElectOptionViewModel.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionViewModel$Companion;", "", "<init>", "()V", "computeValidationErrors", "", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionScreenState$ValidationError;", "option", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionUIModel;", "quantity", "Ljava/math/BigDecimal;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Set<CorporateActionElectOptionScreenState.ValidationError> computeValidationErrors(CorporateActionElectOptionUIModel option, BigDecimal quantity) {
            Intrinsics.checkNotNullParameter(option, "option");
            if (quantity == null || quantity.signum() == 0) {
                return SetsKt.emptySet();
            }
            Set createSetBuilder = SetsKt.createSetBuilder();
            if (option.getCashMovementType() == CorporateActionElectionOptionEntity.CashMovementType.Debit) {
                BigDecimal multiply = quantity.multiply(option.getPrice());
                Intrinsics.checkNotNullExpressionValue(multiply, "multiply(...)");
                if (multiply.compareTo(option.getAvailableCash()) > 0) {
                    createSetBuilder.add(CorporateActionElectOptionScreenState.ValidationError.AboveAvailableCash);
                    return SetsKt.build(createSetBuilder);
                }
            }
            if (quantity.compareTo(option.getElectableQuantity()) > 0) {
                createSetBuilder.add(CorporateActionElectOptionScreenState.ValidationError.AboveMaxQuantity);
            } else {
                BigDecimal minElectableQuantity = option.getMinElectableQuantity();
                if (minElectableQuantity == null) {
                    minElectableQuantity = BigDecimal.ONE;
                }
                if (quantity.compareTo(minElectableQuantity) < 0) {
                    createSetBuilder.add(CorporateActionElectOptionScreenState.ValidationError.BelowMinQuantity);
                } else {
                    BigDecimal quantityStepSize = option.getQuantityStepSize();
                    if (quantityStepSize == null) {
                        quantityStepSize = BigDecimal.ONE;
                    }
                    Intrinsics.checkNotNull(quantityStepSize);
                    BigDecimal remainder = quantity.remainder(quantityStepSize);
                    Intrinsics.checkNotNullExpressionValue(remainder, "remainder(...)");
                    if (remainder.signum() != 0) {
                        createSetBuilder.add(CorporateActionElectOptionScreenState.ValidationError.NotMultipleOfStepSize);
                    }
                }
            }
            return SetsKt.build(createSetBuilder);
        }
    }
}
