package com.moneyfarm.sections.activities;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import com.google.common.net.HttpHeaders;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.core.interactors.activities.GetActivitiesUseCase;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.activities.models.CTA;
import com.moneyfarm.sections.activities.models.CTAStyle;
import com.moneyfarm.sections.activities.models.CTAType;
import com.moneyfarm.sections.activities.models.Entry;
import com.moneyfarm.sections.activities.models.FilterCategory;
import defpackage.isNotAttached;
import io.sentry.protocol.Request;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.text.lookup.StringLookupFactory;

/* compiled from: ActivitiesViewModel.kt */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0003XYZB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010+\u001a\u0004\u0018\u00010\u001a2\b\u0010,\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010-\u001a\u00020&H\u0087@¢\u0006\u0002\u0010.J\u0018\u0010/\u001a\u0004\u0018\u00010\u001a2\u0006\u0010,\u001a\u00020\u001aH\u0086@¢\u0006\u0002\u00100J\u0006\u00101\u001a\u000202J\u000e\u00103\u001a\u00020&H\u0087@¢\u0006\u0002\u00104J\u000e\u00105\u001a\u00020&H\u0087@¢\u0006\u0002\u00104J(\u00106\u001a\u00020\u00122\u000e\b\u0002\u00107\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000b2\b\b\u0002\u00108\u001a\u00020&H\u0082@¢\u0006\u0002\u00109J\u0006\u0010:\u001a\u000202J\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u001f0\u000bJ\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\"0=J\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u001a0?J\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u001a0?J\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u001f0?J\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u001f0?J\u0006\u0010C\u001a\u00020\"J\u0006\u0010D\u001a\u00020\"J\u0010\u0010E\u001a\u00020&2\b\u0010F\u001a\u0004\u0018\u00010\u001aJ\u0006\u0010G\u001a\u00020&J\u0016\u0010H\u001a\u0002022\u0006\u0010F\u001a\u00020\u001a2\u0006\u0010I\u001a\u00020&J\u0016\u0010J\u001a\u0002022\u0006\u0010K\u001a\u00020\u001f2\u0006\u0010I\u001a\u00020&J\u000e\u0010L\u001a\u0002022\u0006\u0010M\u001a\u00020\"J\u000e\u0010N\u001a\u00020&2\u0006\u0010F\u001a\u00020\u001aJ\u000e\u0010O\u001a\u00020&2\u0006\u0010K\u001a\u00020\u001fJ\u000e\u0010P\u001a\u00020&2\u0006\u0010M\u001a\u00020\"J\u0006\u0010Q\u001a\u00020&J\u0006\u0010R\u001a\u000202J\u0006\u0010S\u001a\u000202J\u0006\u0010T\u001a\u00020UJ\b\u0010V\u001a\u00020&H\u0002J\b\u0010W\u001a\u000202H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n0\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000e8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0010R\u001a\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u000b0\u000e8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0010R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020&0(¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*¨\u0006["}, d2 = {"Lcom/moneyfarm/sections/activities/ActivitiesViewModel;", "Lcom/moneyfarm/MfViewModel;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "getActivitiesUseCase", "Lcom/moneyfarm/core/interactors/activities/GetActivitiesUseCase;", "<init>", "(Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/core/interactors/activities/GetActivitiesUseCase;)V", "mEntriesLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "Lcom/moneyfarm/sections/activities/models/Entry;", "entriesLiveData", "Landroidx/lifecycle/LiveData;", "getEntriesLiveData", "()Landroidx/lifecycle/LiveData;", "mEmptyStateLiveData", "Lcom/moneyfarm/sections/activities/ActivitiesViewModel$EmptyState;", "emptyStateLiveData", "getEmptyStateLiveData", "mFiltersLiveData", "Lcom/moneyfarm/sections/activities/ActivitiesViewModel$FilterData;", "filtersLiveData", "getFiltersLiveData", "mForcedDestinationFilter", "", "mAppliedDestinationFilters", "", "mTempDestinationFilters", "mAppliedCategoryFilters", "Lcom/moneyfarm/sections/activities/models/FilterCategory;", "mTempCategoryFilters", "mAppliedDateFilter", "Lcom/moneyfarm/sections/activities/ActivitiesViewModel$Date;", "mTempDateFilter", "_filterChangedFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "filterChangedFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getFilterChangedFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "destinationName", "portfolioId", "revertToAvailableCash", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "portfolioName", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadActivities", "", "hasPortfolios", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasFunds", "getEmptyState", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "onError", "(Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDestinationFilters", "getCategoryFilters", "getDateFilters", "Lkotlin/enums/EnumEntries;", "getAppliedDestinationFilters", "", "getTempDestinationFilters", "getAppliedCategoryFilters", "getTempCategoryFilters", "getAppliedDateFilter", "getTempDateFilter", "setForcedDestinationFilter", "id", "hasForcedDestinationFilter", "setTempDestinationFilter", "selected", "setTempCategoryFilter", "category", "setTempDateFilter", StringLookupFactory.KEY_DATE, "isTempDestinationFilterSelected", "isTempCategoryFilterSelected", "isTempDateFilterSelected", "applyFilters", "onShowFilters", "resetFilters", "filtersCount", "", "filtersChanged", "checkFilters", HttpHeaders.DATE, "EmptyState", "FilterData", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ActivitiesViewModel extends MfViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<Boolean> _filterChangedFlow;
    private final StateFlow<Boolean> filterChangedFlow;
    private final GetActivitiesUseCase getActivitiesUseCase;
    private final Set<FilterCategory> mAppliedCategoryFilters;
    private Date mAppliedDateFilter;
    private final Set<String> mAppliedDestinationFilters;
    private final MutableLiveData<EmptyState> mEmptyStateLiveData;
    private final MutableLiveData<LiveDataResult<List<Entry>>> mEntriesLiveData;
    private final MutableLiveData<List<FilterData>> mFiltersLiveData;
    private String mForcedDestinationFilter;
    private final Set<FilterCategory> mTempCategoryFilters;
    private Date mTempDateFilter;
    private final Set<String> mTempDestinationFilters;
    private final UserDataSource userDataSource;

    public ActivitiesViewModel(UserDataSource userDataSource, GetActivitiesUseCase getActivitiesUseCase) {
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(getActivitiesUseCase, "getActivitiesUseCase");
        this.userDataSource = userDataSource;
        this.getActivitiesUseCase = getActivitiesUseCase;
        this.mEntriesLiveData = new MutableLiveData<>();
        this.mEmptyStateLiveData = new MutableLiveData<>();
        this.mFiltersLiveData = new MutableLiveData<>();
        this.mAppliedDestinationFilters = new LinkedHashSet();
        this.mTempDestinationFilters = new LinkedHashSet();
        this.mAppliedCategoryFilters = new LinkedHashSet();
        this.mTempCategoryFilters = new LinkedHashSet();
        this.mAppliedDateFilter = Date.All;
        this.mTempDateFilter = Date.All;
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(false);
        this._filterChangedFlow = MutableStateFlow;
        this.filterChangedFlow = FlowKt.asStateFlow(MutableStateFlow);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ActivitiesViewModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/sections/activities/ActivitiesViewModel$Date;", "", "title", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTitle-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "All", "Last3Months", "Last6Months", "Last12Months", "getFromDate", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Date {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Date[] $VALUES;
        private final String title;
        public static final Date All = new Date("All", 0, MfSSmithersKey.INSTANCE.m12952getActivityListFilterFilterByDateValueAllJxLJQgU());
        public static final Date Last3Months = new Date("Last3Months", 1, MfSSmithersKey.INSTANCE.m12954getActivityListFilterFilterByDateValueLast3MonthsJxLJQgU());
        public static final Date Last6Months = new Date("Last6Months", 2, MfSSmithersKey.INSTANCE.m12955getActivityListFilterFilterByDateValueLast6MonthsJxLJQgU());
        public static final Date Last12Months = new Date("Last12Months", 3, MfSSmithersKey.INSTANCE.m12953getActivityListFilterFilterByDateValueLast12MonthsJxLJQgU());

        /* compiled from: ActivitiesViewModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Date.values().length];
                try {
                    iArr[Date.All.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Date.Last3Months.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Date.Last6Months.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Date.Last12Months.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private static final /* synthetic */ Date[] $values() {
            return new Date[]{All, Last3Months, Last6Months, Last12Months};
        }

        public static EnumEntries<Date> getEntries() {
            return $ENTRIES;
        }

        public static Date valueOf(String str) {
            return (Date) Enum.valueOf(Date.class, str);
        }

        public static Date[] values() {
            return (Date[]) $VALUES.clone();
        }

        private Date(String str, int i, String str2) {
            this.title = str2;
        }

        /* renamed from: getTitle-JxLJQgU, reason: not valid java name and from getter */
        public final String getTitle() {
            return this.title;
        }

        static {
            Date[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        public final String getFromDate() {
            Calendar calendar;
            int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
            if (i == 1) {
                calendar = null;
            } else if (i == 2) {
                calendar = Calendar.getInstance();
                calendar.add(2, -3);
            } else if (i == 3) {
                calendar = Calendar.getInstance();
                calendar.add(2, -6);
            } else {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                calendar = Calendar.getInstance();
                calendar.add(1, -1);
            }
            if (calendar == null) {
                return null;
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format("%4d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(5))}, 3));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }
    }

    /* compiled from: ActivitiesViewModel.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0012\u0013\u0014B+\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u0082\u0001\u0003\u0015\u0016\u0017¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/activities/ActivitiesViewModel$EmptyState;", "Ljava/io/Serializable;", "title", "", "text", "cta", "Lcom/moneyfarm/sections/activities/models/CTA;", "showFiltersMenuItem", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/activities/models/CTA;Z)V", "getTitle", "()Ljava/lang/String;", "getText", "getCta", "()Lcom/moneyfarm/sections/activities/models/CTA;", "getShowFiltersMenuItem", "()Z", "Error", "Generic", "Hidden", "Lcom/moneyfarm/sections/activities/ActivitiesViewModel$EmptyState$Error;", "Lcom/moneyfarm/sections/activities/ActivitiesViewModel$EmptyState$Generic;", "Lcom/moneyfarm/sections/activities/ActivitiesViewModel$EmptyState$Hidden;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static abstract class EmptyState implements Serializable {
        public static final int $stable = 0;
        private final CTA cta;
        private final boolean showFiltersMenuItem;
        private final String text;
        private final String title;

        public /* synthetic */ EmptyState(String str, String str2, CTA cta, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, cta, z);
        }

        private EmptyState(String str, String str2, CTA cta, boolean z) {
            this.title = str;
            this.text = str2;
            this.cta = cta;
            this.showFiltersMenuItem = z;
        }

        public CTA getCta() {
            return this.cta;
        }

        public final boolean getShowFiltersMenuItem() {
            return this.showFiltersMenuItem;
        }

        public final String getText() {
            return this.text;
        }

        public final String getTitle() {
            return this.title;
        }

        /* compiled from: ActivitiesViewModel.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/activities/ActivitiesViewModel$EmptyState$Error;", "Lcom/moneyfarm/sections/activities/ActivitiesViewModel$EmptyState;", "title", "", "text", "cta", "Lcom/moneyfarm/sections/activities/models/CTA;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/activities/models/CTA;)V", "getCta", "()Lcom/moneyfarm/sections/activities/models/CTA;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Error extends EmptyState {
            public static final int $stable = 0;
            private final CTA cta;

            @Override // com.moneyfarm.sections.activities.ActivitiesViewModel.EmptyState
            public CTA getCta() {
                return this.cta;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(String title, String text, CTA cta) {
                super(title, text, cta, false, null);
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(cta, "cta");
                this.cta = cta;
            }
        }

        /* compiled from: ActivitiesViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\t\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/activities/ActivitiesViewModel$EmptyState$Generic;", "Lcom/moneyfarm/sections/activities/ActivitiesViewModel$EmptyState;", "icon", "Lcom/moneyfarm/ds/IconInterface;", "title", "", "text", "showFiltersMenuItem", "", "cta", "Lcom/moneyfarm/sections/activities/models/CTA;", "<init>", "(Lcom/moneyfarm/ds/IconInterface;Ljava/lang/String;Ljava/lang/String;ZLcom/moneyfarm/sections/activities/models/CTA;)V", "getIcon", "()Lcom/moneyfarm/ds/IconInterface;", "getCta", "()Lcom/moneyfarm/sections/activities/models/CTA;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Generic extends EmptyState {
            public static final int $stable = 8;
            private final CTA cta;
            private final IconInterface icon;

            public /* synthetic */ Generic(IconInterface iconInterface, String str, String str2, boolean z, CTA cta, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(iconInterface, str, str2, (i & 8) != 0 ? false : z, (i & 16) != 0 ? null : cta);
            }

            @Override // com.moneyfarm.sections.activities.ActivitiesViewModel.EmptyState
            public CTA getCta() {
                return this.cta;
            }

            public final IconInterface getIcon() {
                return this.icon;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Generic(IconInterface iconInterface, String title, String text, boolean z, CTA cta) {
                super(title, text, cta, z, null);
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(text, "text");
                this.icon = iconInterface;
                this.cta = cta;
            }
        }

        /* compiled from: ActivitiesViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/activities/ActivitiesViewModel$EmptyState$Hidden;", "Lcom/moneyfarm/sections/activities/ActivitiesViewModel$EmptyState;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Hidden extends EmptyState {
            public static final int $stable = 0;

            public Hidden() {
                super("", "", null, false, null);
            }
        }
    }

    /* compiled from: ActivitiesViewModel.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/activities/ActivitiesViewModel$FilterData;", "", "id", "", "name", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class FilterData {
        public static final int $stable = 0;
        private final String id;
        private final String name;

        public static /* synthetic */ FilterData copy$default(FilterData filterData, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = filterData.id;
            }
            if ((i & 2) != 0) {
                str2 = filterData.name;
            }
            return filterData.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        public final FilterData copy(String id, String name) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new FilterData(id, name);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FilterData)) {
                return false;
            }
            FilterData filterData = (FilterData) other;
            return Intrinsics.areEqual(this.id, filterData.id) && Intrinsics.areEqual(this.name, filterData.name);
        }

        public int hashCode() {
            int hashCode = this.id.hashCode() * 31;
            String str = this.name;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "FilterData(id=" + this.id + ", name=" + this.name + ")";
        }

        public FilterData(String id, String str) {
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
            this.name = str;
        }

        public final String getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }
    }

    public final LiveData<LiveDataResult<List<Entry>>> getEntriesLiveData() {
        return this.mEntriesLiveData;
    }

    public final LiveData<EmptyState> getEmptyStateLiveData() {
        return this.mEmptyStateLiveData;
    }

    public final LiveData<List<FilterData>> getFiltersLiveData() {
        return this.mFiltersLiveData;
    }

    public final StateFlow<Boolean> getFilterChangedFlow() {
        return this.filterChangedFlow;
    }

    public static /* synthetic */ Object destinationName$default(ActivitiesViewModel activitiesViewModel, String str, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return activitiesViewModel.destinationName(str, z, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0075 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object destinationName(String str, boolean z, Continuation<? super String> continuation) {
        ActivitiesViewModel$destinationName$1 activitiesViewModel$destinationName$1;
        int i;
        if (continuation instanceof ActivitiesViewModel$destinationName$1) {
            activitiesViewModel$destinationName$1 = (ActivitiesViewModel$destinationName$1) continuation;
            if ((activitiesViewModel$destinationName$1.label & Integer.MIN_VALUE) != 0) {
                activitiesViewModel$destinationName$1.label -= Integer.MIN_VALUE;
                Object obj = activitiesViewModel$destinationName$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = activitiesViewModel$destinationName$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (str == null) {
                        if (z) {
                            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12903getActivityDestinationCashJxLJQgU(), new MfSParam[0]);
                        }
                        return null;
                    }
                    activitiesViewModel$destinationName$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    activitiesViewModel$destinationName$1.Z$0 = z;
                    activitiesViewModel$destinationName$1.label = 1;
                    obj = portfolioName(str, activitiesViewModel$destinationName$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    boolean z2 = activitiesViewModel$destinationName$1.Z$0;
                    ResultKt.throwOnFailure(obj);
                }
                String str2 = (String) obj;
                return str2 != null ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12904getActivityDestinationUnknownPortfolioJxLJQgU(), new MfSParam[0]) : str2;
            }
        }
        activitiesViewModel$destinationName$1 = new ActivitiesViewModel$destinationName$1(this, continuation);
        Object obj2 = activitiesViewModel$destinationName$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = activitiesViewModel$destinationName$1.label;
        if (i != 0) {
        }
        String str22 = (String) obj2;
        if (str22 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object portfolioName(String str, Continuation<? super String> continuation) {
        ActivitiesViewModel$portfolioName$1 activitiesViewModel$portfolioName$1;
        int i;
        List list;
        Object obj;
        if (continuation instanceof ActivitiesViewModel$portfolioName$1) {
            activitiesViewModel$portfolioName$1 = (ActivitiesViewModel$portfolioName$1) continuation;
            if ((activitiesViewModel$portfolioName$1.label & Integer.MIN_VALUE) != 0) {
                activitiesViewModel$portfolioName$1.label -= Integer.MIN_VALUE;
                Object obj2 = activitiesViewModel$portfolioName$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = activitiesViewModel$portfolioName$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    UserDataSource userDataSource = this.userDataSource;
                    activitiesViewModel$portfolioName$1.L$0 = str;
                    activitiesViewModel$portfolioName$1.label = 1;
                    obj2 = userDataSource.getAccounts(activitiesViewModel$portfolioName$1);
                    if (obj2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = (String) activitiesViewModel$portfolioName$1.L$0;
                    ResultKt.throwOnFailure(obj2);
                }
                list = (List) ((Either) obj2).getOrNull();
                if (list != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        CollectionsKt.addAll(arrayList, ((AccountEntity) it.next()).getPortfolioPreviews());
                    }
                    Iterator it2 = arrayList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it2.next();
                        if (Intrinsics.areEqual(((AccountEntity.PortfolioPreview) obj).getId(), str)) {
                            break;
                        }
                    }
                    AccountEntity.PortfolioPreview portfolioPreview = (AccountEntity.PortfolioPreview) obj;
                    if (portfolioPreview != null) {
                        return portfolioPreview.getName();
                    }
                }
                return null;
            }
        }
        activitiesViewModel$portfolioName$1 = new ActivitiesViewModel$portfolioName$1(this, continuation);
        Object obj22 = activitiesViewModel$portfolioName$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = activitiesViewModel$portfolioName$1.label;
        if (i != 0) {
        }
        list = (List) ((Either) obj22).getOrNull();
        if (list != null) {
        }
        return null;
    }

    public final void loadActivities() {
        this.mEntriesLiveData.postValue(new LiveDataResult.Loading(true, null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ActivitiesViewModel$loadActivities$1(this, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object hasPortfolios(Continuation<? super Boolean> continuation) {
        ActivitiesViewModel$hasPortfolios$1 activitiesViewModel$hasPortfolios$1;
        int i;
        if (continuation instanceof ActivitiesViewModel$hasPortfolios$1) {
            activitiesViewModel$hasPortfolios$1 = (ActivitiesViewModel$hasPortfolios$1) continuation;
            if ((activitiesViewModel$hasPortfolios$1.label & Integer.MIN_VALUE) != 0) {
                activitiesViewModel$hasPortfolios$1.label -= Integer.MIN_VALUE;
                Object obj = activitiesViewModel$hasPortfolios$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = activitiesViewModel$hasPortfolios$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserDataSource userDataSource = this.userDataSource;
                    activitiesViewModel$hasPortfolios$1.label = 1;
                    obj = userDataSource.getAccounts(activitiesViewModel$hasPortfolios$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                List list = (List) ((Either) obj).getOrNull();
                return Boxing.boxBoolean(list == null ? isNotAttached.hasPortfolios((List<AccountEntity>) list) : false);
            }
        }
        activitiesViewModel$hasPortfolios$1 = new ActivitiesViewModel$hasPortfolios$1(this, continuation);
        Object obj2 = activitiesViewModel$hasPortfolios$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = activitiesViewModel$hasPortfolios$1.label;
        if (i != 0) {
        }
        List list2 = (List) ((Either) obj2).getOrNull();
        return Boxing.boxBoolean(list2 == null ? isNotAttached.hasPortfolios((List<AccountEntity>) list2) : false);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object hasFunds(Continuation<? super Boolean> continuation) {
        ActivitiesViewModel$hasFunds$1 activitiesViewModel$hasFunds$1;
        int i;
        boolean z;
        UserEntity userEntity;
        boolean z2;
        UserEntity.FinancialInfo financialInfo;
        if (continuation instanceof ActivitiesViewModel$hasFunds$1) {
            activitiesViewModel$hasFunds$1 = (ActivitiesViewModel$hasFunds$1) continuation;
            if ((activitiesViewModel$hasFunds$1.label & Integer.MIN_VALUE) != 0) {
                activitiesViewModel$hasFunds$1.label -= Integer.MIN_VALUE;
                Object obj = activitiesViewModel$hasFunds$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = activitiesViewModel$hasFunds$1.label;
                z = true;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserDataSource userDataSource = this.userDataSource;
                    activitiesViewModel$hasFunds$1.label = 1;
                    obj = userDataSource.getUser(activitiesViewModel$hasFunds$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                userEntity = (UserEntity) ((Either) obj).getOrNull();
                z2 = false;
                if (userEntity != null && (financialInfo = userEntity.getFinancialInfo()) != null) {
                    if (financialInfo.getNetContribution().doubleValue() <= 0.0d && financialInfo.getAvailableCash().doubleValue() <= 0.0d) {
                        z = false;
                    }
                    z2 = z;
                }
                return Boxing.boxBoolean(z2);
            }
        }
        activitiesViewModel$hasFunds$1 = new ActivitiesViewModel$hasFunds$1(this, continuation);
        Object obj2 = activitiesViewModel$hasFunds$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = activitiesViewModel$hasFunds$1.label;
        z = true;
        if (i != 0) {
        }
        userEntity = (UserEntity) ((Either) obj2).getOrNull();
        z2 = false;
        if (userEntity != null) {
            if (financialInfo.getNetContribution().doubleValue() <= 0.0d) {
                z = false;
            }
            z2 = z;
        }
        return Boxing.boxBoolean(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0164, code lost:
    
        if (r2 == r4) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getEmptyState(List<?> list, boolean z, Continuation<? super EmptyState> continuation) {
        ActivitiesViewModel$getEmptyState$1 activitiesViewModel$getEmptyState$1;
        Object obj;
        int i;
        List<?> list2;
        boolean z2 = z;
        if (continuation instanceof ActivitiesViewModel$getEmptyState$1) {
            activitiesViewModel$getEmptyState$1 = (ActivitiesViewModel$getEmptyState$1) continuation;
            if ((activitiesViewModel$getEmptyState$1.label & Integer.MIN_VALUE) != 0) {
                activitiesViewModel$getEmptyState$1.label -= Integer.MIN_VALUE;
                obj = activitiesViewModel$getEmptyState$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = activitiesViewModel$getEmptyState$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (z2) {
                        return new EmptyState.Error(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12938getActivityListEmptyErrorTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12937getActivityListEmptyErrorMarkdownJxLJQgU(), new MfSParam[0]), new CTA(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12936getActivityListEmptyErrorCtaJxLJQgU(), new MfSParam[0]), CTAStyle.Link, CTAType.ReloadOnError));
                    }
                    List<?> list3 = list;
                    if (list3 != null && !list3.isEmpty()) {
                        return new EmptyState.Hidden();
                    }
                    if (filtersCount() <= 0) {
                        activitiesViewModel$getEmptyState$1.L$0 = SpillingKt.nullOutSpilledVariable(list);
                        activitiesViewModel$getEmptyState$1.Z$0 = z2;
                        activitiesViewModel$getEmptyState$1.label = 1;
                        obj = hasPortfolios(activitiesViewModel$getEmptyState$1);
                        if (obj != coroutine_suspended) {
                            list2 = list;
                        }
                        return coroutine_suspended;
                    }
                    return new EmptyState.Generic(HugeIcons.INSTANCE.getIcon("filter-horizontal"), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12942getActivityListEmptyNoFilterResultTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12941getActivityListEmptyNoFilterResultMarkdownJxLJQgU(), new MfSParam[0]), true, new CTA(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12940getActivityListEmptyNoFilterResultCtaJxLJQgU(), new MfSParam[0]), CTAStyle.Link, CTAType.OpenFilters));
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    boolean z3 = activitiesViewModel$getEmptyState$1.Z$0;
                    ResultKt.throwOnFailure(obj);
                    if (!((Boolean) obj).booleanValue()) {
                        return new EmptyState.Generic(HugeIcons.INSTANCE.getIcon("arrow-data-transfer-horizontal"), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12945getActivityListEmptyNoFundsTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12944getActivityListEmptyNoFundsMarkdownJxLJQgU(), new MfSParam[0]), false, new CTA(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12943getActivityListEmptyNoFundsCtaJxLJQgU(), new MfSParam[0]), CTAStyle.Button, CTAType.AddFunds), 8, null);
                    }
                    return new EmptyState.Generic(HugeIcons.INSTANCE.getIcon("arrow-data-transfer-horizontal"), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12949getActivityListEmptyTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12939getActivityListEmptyMarkdownJxLJQgU(), new MfSParam[0]), false, null, 24, null);
                }
                z2 = activitiesViewModel$getEmptyState$1.Z$0;
                list2 = (List) activitiesViewModel$getEmptyState$1.L$0;
                ResultKt.throwOnFailure(obj);
                if (((Boolean) obj).booleanValue()) {
                    return new EmptyState.Generic(HugeIcons.INSTANCE.getIcon("arrow-data-transfer-horizontal"), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12948getActivityListEmptyNoPortfoliosTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12947getActivityListEmptyNoPortfoliosMarkdownJxLJQgU(), new MfSParam[0]), false, new CTA(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12946getActivityListEmptyNoPortfoliosCtaJxLJQgU(), new MfSParam[0]), CTAStyle.Button, CTAType.CreatePortfolio), 8, null);
                }
                activitiesViewModel$getEmptyState$1.L$0 = SpillingKt.nullOutSpilledVariable(list2);
                activitiesViewModel$getEmptyState$1.Z$0 = z2;
                activitiesViewModel$getEmptyState$1.label = 2;
                obj = hasFunds(activitiesViewModel$getEmptyState$1);
            }
        }
        activitiesViewModel$getEmptyState$1 = new ActivitiesViewModel$getEmptyState$1(this, continuation);
        obj = activitiesViewModel$getEmptyState$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = activitiesViewModel$getEmptyState$1.label;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object getEmptyState$default(ActivitiesViewModel activitiesViewModel, List list, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return activitiesViewModel.getEmptyState(list, z, continuation);
    }

    public final void getDestinationFilters() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ActivitiesViewModel$getDestinationFilters$1(this, null), 3, null);
    }

    public final List<FilterCategory> getCategoryFilters() {
        EnumEntries<FilterCategory> entries = FilterCategory.getEntries();
        ArrayList arrayList = new ArrayList();
        for (Object obj : entries) {
            if (((FilterCategory) obj) != FilterCategory.Default) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final EnumEntries<Date> getDateFilters() {
        return Date.getEntries();
    }

    public final Set<String> getAppliedDestinationFilters() {
        return CollectionsKt.toSet(this.mAppliedDestinationFilters);
    }

    public final Set<String> getTempDestinationFilters() {
        return CollectionsKt.toSet(this.mTempDestinationFilters);
    }

    public final Set<FilterCategory> getAppliedCategoryFilters() {
        return CollectionsKt.toSet(this.mAppliedCategoryFilters);
    }

    public final Set<FilterCategory> getTempCategoryFilters() {
        return CollectionsKt.toSet(this.mTempCategoryFilters);
    }

    /* renamed from: getAppliedDateFilter, reason: from getter */
    public final Date getMAppliedDateFilter() {
        return this.mAppliedDateFilter;
    }

    /* renamed from: getTempDateFilter, reason: from getter */
    public final Date getMTempDateFilter() {
        return this.mTempDateFilter;
    }

    public final boolean setForcedDestinationFilter(String id) {
        this.mForcedDestinationFilter = id;
        this.mTempDestinationFilters.clear();
        if (id != null) {
            this.mTempDestinationFilters.add(id);
        }
        return applyFilters();
    }

    public final boolean hasForcedDestinationFilter() {
        return this.mForcedDestinationFilter != null;
    }

    public final void setTempDestinationFilter(String id, boolean selected) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (selected) {
            this.mTempDestinationFilters.add(id);
        } else {
            this.mTempDestinationFilters.remove(id);
        }
        checkFilters();
    }

    public final void setTempCategoryFilter(FilterCategory category, boolean selected) {
        Intrinsics.checkNotNullParameter(category, "category");
        if (selected) {
            this.mTempCategoryFilters.add(category);
        } else {
            this.mTempCategoryFilters.remove(category);
        }
        checkFilters();
    }

    public final void setTempDateFilter(Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        this.mTempDateFilter = date;
        checkFilters();
    }

    public final boolean isTempDestinationFilterSelected(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.mTempDestinationFilters.contains(id);
    }

    public final boolean isTempCategoryFilterSelected(FilterCategory category) {
        Intrinsics.checkNotNullParameter(category, "category");
        return this.mTempCategoryFilters.contains(category);
    }

    public final boolean isTempDateFilterSelected(Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return this.mTempDateFilter == date;
    }

    public final boolean applyFilters() {
        checkFilters();
        boolean filtersChanged = filtersChanged();
        if (filtersChanged) {
            this.mAppliedDestinationFilters.clear();
            this.mAppliedDestinationFilters.addAll(this.mTempDestinationFilters);
            this.mAppliedCategoryFilters.clear();
            this.mAppliedCategoryFilters.addAll(this.mTempCategoryFilters);
            this.mAppliedDateFilter = this.mTempDateFilter;
            loadActivities();
        }
        this.mTempDestinationFilters.clear();
        this.mTempCategoryFilters.clear();
        return filtersChanged;
    }

    public final void onShowFilters() {
        Set<String> set = this.mTempDestinationFilters;
        set.clear();
        set.addAll(this.mAppliedDestinationFilters);
        Set<FilterCategory> set2 = this.mTempCategoryFilters;
        set2.clear();
        set2.addAll(this.mAppliedCategoryFilters);
        this.mTempDateFilter = this.mAppliedDateFilter;
        checkFilters();
    }

    public final void resetFilters() {
        this.mTempDestinationFilters.clear();
        String str = this.mForcedDestinationFilter;
        if (str != null) {
            this.mTempDestinationFilters.add(str);
        }
        this.mTempCategoryFilters.clear();
        this.mTempDateFilter = Date.All;
        checkFilters();
    }

    public final int filtersCount() {
        int i = (this.mForcedDestinationFilter != null || this.mAppliedDestinationFilters.isEmpty()) ? 0 : 1;
        if (!this.mAppliedCategoryFilters.isEmpty()) {
            i++;
        }
        return this.mAppliedDateFilter != Date.All ? i + 1 : i;
    }

    private final boolean filtersChanged() {
        return (Intrinsics.areEqual(this.mAppliedDestinationFilters, this.mTempDestinationFilters) && Intrinsics.areEqual(this.mAppliedCategoryFilters, this.mTempCategoryFilters) && this.mAppliedDateFilter == this.mTempDateFilter) ? false : true;
    }

    private final void checkFilters() {
        this._filterChangedFlow.tryEmit(Boolean.valueOf(filtersChanged()));
    }
}
