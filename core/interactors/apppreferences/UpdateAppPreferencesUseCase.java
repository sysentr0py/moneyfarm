package com.moneyfarm.core.interactors.apppreferences;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.interactors.AbsUseCase;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.data.p002enum.PerformanceType;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UpdateAppPreferencesUseCase.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0004\u0012\u00020\u00050\u0001:\u0001\u000fB\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\"\u0010\f\u001a\u00020\u00052\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0096@¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/core/interactors/apppreferences/UpdateAppPreferencesUseCase;", "Lcom/moneyfarm/core/interactors/AbsUseCase;", "Lkotlin/Pair;", "Lcom/moneyfarm/core/interactors/apppreferences/UpdateAppPreferencesUseCase$PREFERENCE;", "", "", "preferencesManager", "Lcom/moneyfarm/core/utils/PreferencesManager;", "dataManager", "Lcom/moneyfarm/core/Datamanager;", "<init>", "(Lcom/moneyfarm/core/utils/PreferencesManager;Lcom/moneyfarm/core/Datamanager;)V", "execute", "input", "(Lkotlin/Pair;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "PREFERENCE", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class UpdateAppPreferencesUseCase extends AbsUseCase<Pair<? extends PREFERENCE, ? extends Object>, Boolean> {
    public static final int $stable = 8;
    private final Datamanager dataManager;
    private final PreferencesManager preferencesManager;

    /* compiled from: UpdateAppPreferencesUseCase.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PREFERENCE.values().length];
            try {
                iArr[PREFERENCE.PERFORMANCE_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public UpdateAppPreferencesUseCase(PreferencesManager preferencesManager, Datamanager dataManager) {
        Intrinsics.checkNotNullParameter(preferencesManager, "preferencesManager");
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        this.preferencesManager = preferencesManager;
        this.dataManager = dataManager;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: UpdateAppPreferencesUseCase.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/moneyfarm/core/interactors/apppreferences/UpdateAppPreferencesUseCase$PREFERENCE;", "", "<init>", "(Ljava/lang/String;I)V", "PERFORMANCE_TYPE", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class PREFERENCE {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PREFERENCE[] $VALUES;
        public static final PREFERENCE PERFORMANCE_TYPE = new PREFERENCE("PERFORMANCE_TYPE", 0);

        private static final /* synthetic */ PREFERENCE[] $values() {
            return new PREFERENCE[]{PERFORMANCE_TYPE};
        }

        public static EnumEntries<PREFERENCE> getEntries() {
            return $ENTRIES;
        }

        public static PREFERENCE valueOf(String str) {
            return (PREFERENCE) Enum.valueOf(PREFERENCE.class, str);
        }

        public static PREFERENCE[] values() {
            return (PREFERENCE[]) $VALUES.clone();
        }

        private PREFERENCE(String str, int i) {
        }

        static {
            PREFERENCE[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.moneyfarm.core.interactors.AbsUseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object execute(Pair<? extends PREFERENCE, ? extends Object> pair, Continuation<? super Boolean> continuation) {
        UpdateAppPreferencesUseCase$execute$1 updateAppPreferencesUseCase$execute$1;
        int i;
        if (continuation instanceof UpdateAppPreferencesUseCase$execute$1) {
            updateAppPreferencesUseCase$execute$1 = (UpdateAppPreferencesUseCase$execute$1) continuation;
            if ((updateAppPreferencesUseCase$execute$1.label & Integer.MIN_VALUE) != 0) {
                updateAppPreferencesUseCase$execute$1.label -= Integer.MIN_VALUE;
                Object obj = updateAppPreferencesUseCase$execute$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = updateAppPreferencesUseCase$execute$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (WhenMappings.$EnumSwitchMapping$0[pair.getFirst().ordinal()] != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Object second = pair.getSecond();
                    Intrinsics.checkNotNull(second, "null cannot be cast to non-null type com.moneyfarm.data.enum.PerformanceType");
                    PerformanceType performanceType = (PerformanceType) second;
                    this.preferencesManager.setPortfolioPerformanceType(performanceType);
                    Datamanager datamanager = this.dataManager;
                    Map<String, String> mapOf = MapsKt.mapOf(TuplesKt.to("performanceType", performanceType.getKey()));
                    updateAppPreferencesUseCase$execute$1.L$0 = SpillingKt.nullOutSpilledVariable(pair);
                    updateAppPreferencesUseCase$execute$1.L$1 = SpillingKt.nullOutSpilledVariable(performanceType);
                    updateAppPreferencesUseCase$execute$1.label = 1;
                    obj = datamanager.updateAppPreferences(mapOf, updateAppPreferencesUseCase$execute$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Boxing.boxBoolean(true);
            }
        }
        updateAppPreferencesUseCase$execute$1 = new UpdateAppPreferencesUseCase$execute$1(this, continuation);
        Object obj2 = updateAppPreferencesUseCase$execute$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = updateAppPreferencesUseCase$execute$1.label;
        if (i != 0) {
        }
        return Boxing.boxBoolean(true);
    }
}
