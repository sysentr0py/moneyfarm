package com.moneyfarm.sections.activities.trade;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentTransaction;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.databinding.ScreenTradeDetailBinding;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.activities.models.ActivityData;
import com.moneyfarm.sections.activities.models.Entry;
import com.moneyfarm.sections.activities.trade.TradeDetailActivity;
import com.moneyfarm.sections.activities.trade.models.TradeDetailsSection;
import io.sentry.rrweb.RRWebVideoEvent;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradeDetailActivity.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0002\b\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/activities/trade/TradeDetailActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "TradeDetailFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class TradeDetailActivity extends MfAbsPinActivity {
    public static final String PARAM_ENTRY = "PARAM_ENTRY";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: TradeDetailActivity.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0012\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014*\u00020\fH\u0002J\u0012\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014*\u00020\fH\u0002R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0003R\u0018\u0010\r\u001a\u00020\u0005*\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u00020\u0011*\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/activities/trade/TradeDetailActivity$Companion;", "", "<init>", "()V", TradeDetailActivity.PARAM_ENTRY, "", "getPARAM_ENTRY$annotations", "launch", "", "context", "Landroid/content/Context;", "entry", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup;", "formattedDate", "getFormattedDate", "(Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup;)Ljava/lang/String;", "isBondMaturityGroup", "", "(Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup;)Z", "buildBondMaturitySections", "", "Lcom/moneyfarm/sections/activities/trade/models/TradeDetailsSection;", "buildCorporateActionSections", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {

        /* compiled from: TradeDetailActivity.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ActivityData.SubReason.values().length];
                try {
                    iArr[ActivityData.SubReason.Maturity.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ActivityData.SubReason.PartialMaturity.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ActivityData.SubReason.EarlyMaturity.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getPARAM_ENTRY$annotations() {
        }

        private Companion() {
        }

        public final void launch(Context context, Entry.EntriesGroup entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            if (context != null) {
                context.startActivity(new Intent(context, (Class<?>) TradeDetailActivity.class).putExtra(TradeDetailActivity.PARAM_ENTRY, entry));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String getFormattedDate(Entry.EntriesGroup entriesGroup) {
            String date;
            String formatDateMedium;
            ActivityData activityData = (ActivityData) CollectionsKt.firstOrNull((List) entriesGroup.getActivities());
            return (activityData == null || (date = activityData.getDate()) == null || (formatDateMedium = MfStringUtils.INSTANCE.formatDateMedium(date)) == null) ? "" : formatDateMedium;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isBondMaturityGroup(Entry.EntriesGroup entriesGroup) {
            ActivityData.SubReason[] subReasonArr = {ActivityData.SubReason.Maturity, ActivityData.SubReason.PartialMaturity, ActivityData.SubReason.EarlyMaturity};
            ActivityData activityData = (ActivityData) CollectionsKt.firstOrNull((List) entriesGroup.getActivities());
            return ArraysKt.contains(subReasonArr, activityData != null ? activityData.getSubReason() : null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List<TradeDetailsSection> buildBondMaturitySections(Entry.EntriesGroup entriesGroup) {
            TradeDetailsSection.InfoCta infoCta;
            List createListBuilder = CollectionsKt.createListBuilder();
            createListBuilder.add(new TradeDetailsSection.Header.WithAmount(String.valueOf(entriesGroup.getSubtitle()), TradeDetailActivity.INSTANCE.getFormattedDate(entriesGroup), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12920getActivityDetailHeadlineMaturityReceivedLabelJxLJQgU(), new MfSParam[0]), entriesGroup.getSoldAmountFormatted()));
            List<ActivityData> activities = entriesGroup.getActivities();
            if (!(activities instanceof Collection) || !activities.isEmpty()) {
                Iterator<T> it = activities.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (((ActivityData) it.next()).getSide() == ActivityData.Side.Sell) {
                        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12931getActivityDetailTradePositionClosedTitleJxLJQgU(), new MfSParam[0]);
                        List<ActivityData> activities2 = entriesGroup.getActivities();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : activities2) {
                            if (((ActivityData) obj).getSide() == ActivityData.Side.Sell) {
                                arrayList.add(obj);
                            }
                        }
                        createListBuilder.add(new TradeDetailsSection.Trades(m12700smithersCeaDx_A, arrayList));
                    }
                }
            }
            ActivityData.SubReason subReason = ((ActivityData) CollectionsKt.first((List) entriesGroup.getActivities())).getSubReason();
            int i = subReason == null ? -1 : WhenMappings.$EnumSwitchMapping$0[subReason.ordinal()];
            if (i == 1) {
                infoCta = new TradeDetailsSection.InfoCta(MfSSmithersKey.INSTANCE.m12912getActivityDetailFinalMaturityCtaJxLJQgU(), MfSSmithersKey.INSTANCE.m12914getActivityDetailFinalMaturityModalTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m12913getActivityDetailFinalMaturityModalBodyMarkdownJxLJQgU(), null);
            } else if (i == 2) {
                infoCta = new TradeDetailsSection.InfoCta(MfSSmithersKey.INSTANCE.m12922getActivityDetailPartialMaturityCtaJxLJQgU(), MfSSmithersKey.INSTANCE.m12924getActivityDetailPartialMaturityModalTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m12923getActivityDetailPartialMaturityModalBodyMarkdownJxLJQgU(), null);
            } else if (i == 3) {
                infoCta = new TradeDetailsSection.InfoCta(MfSSmithersKey.INSTANCE.m12908getActivityDetailEarlyMaturityCtaJxLJQgU(), MfSSmithersKey.INSTANCE.m12910getActivityDetailEarlyMaturityModalTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m12909getActivityDetailEarlyMaturityModalBodyMarkdownJxLJQgU(), null);
            } else {
                throw new IllegalStateException("Activities are not of type bond Maturity");
            }
            createListBuilder.add(infoCta);
            return CollectionsKt.build(createListBuilder);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List<TradeDetailsSection> buildCorporateActionSections(Entry.EntriesGroup entriesGroup) {
            List createListBuilder = CollectionsKt.createListBuilder();
            createListBuilder.add(new TradeDetailsSection.Header.WithBoughtAndSold(String.valueOf(entriesGroup.getSubtitle()), TradeDetailActivity.INSTANCE.getFormattedDate(entriesGroup), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12918getActivityDetailHeadlineCorporateActionAddedValueJxLJQgU(), new MfSParam[0]), entriesGroup.getPurchasedAmountFormatted(), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12919getActivityDetailHeadlineCorporateActionRemovedValueJxLJQgU(), new MfSParam[0]), entriesGroup.getSoldAmountFormatted()));
            List<ActivityData> activities = entriesGroup.getActivities();
            if (!(activities instanceof Collection) || !activities.isEmpty()) {
                Iterator<T> it = activities.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (((ActivityData) it.next()).getSide() == ActivityData.Side.Buy) {
                        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12927getActivityDetailTradeCorporateActionAddedJxLJQgU(), new MfSParam[0]);
                        List<ActivityData> activities2 = entriesGroup.getActivities();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : activities2) {
                            if (((ActivityData) obj).getSide() == ActivityData.Side.Buy) {
                                arrayList.add(obj);
                            }
                        }
                        createListBuilder.add(new TradeDetailsSection.Trades(m12700smithersCeaDx_A, arrayList));
                    }
                }
            }
            List<ActivityData> activities3 = entriesGroup.getActivities();
            if (!(activities3 instanceof Collection) || !activities3.isEmpty()) {
                Iterator<T> it2 = activities3.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (((ActivityData) it2.next()).getSide() == ActivityData.Side.Sell) {
                        String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12928getActivityDetailTradeCorporateActionRemovedJxLJQgU(), new MfSParam[0]);
                        List<ActivityData> activities4 = entriesGroup.getActivities();
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : activities4) {
                            if (((ActivityData) obj2).getSide() == ActivityData.Side.Sell) {
                                arrayList2.add(obj2);
                            }
                        }
                        createListBuilder.add(new TradeDetailsSection.Trades(m12700smithersCeaDx_A2, arrayList2));
                    }
                }
            }
            createListBuilder.add(TradeDetailsSection.CorporateActionsInfo.INSTANCE);
            return CollectionsKt.build(createListBuilder);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Object obj;
        super.onCreate(savedInstanceState);
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        int i = R.id.mainContent;
        TradeDetailFragment.Companion companion = TradeDetailFragment.INSTANCE;
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            obj = intent.getSerializableExtra(PARAM_ENTRY, Entry.EntriesGroup.class);
        } else {
            Object serializableExtra = intent.getSerializableExtra(PARAM_ENTRY);
            if (!(serializableExtra instanceof Entry.EntriesGroup)) {
                serializableExtra = null;
            }
            obj = (Serializable) ((Entry.EntriesGroup) serializableExtra);
        }
        Entry.EntriesGroup entriesGroup = (Entry.EntriesGroup) obj;
        if (entriesGroup == null) {
            throw new IllegalStateException("Extra not found");
        }
        beginTransaction.replace(i, companion.newInstance(entriesGroup)).commitAllowingStateLoss();
    }

    /* compiled from: TradeDetailActivity.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J$\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u001a\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/activities/trade/TradeDetailActivity$TradeDetailFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "entry", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup;", "getEntry", "()Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup;", "entry$delegate", "Lkotlin/Lazy;", "binding", "Lcom/moneyfarm/databinding/ScreenTradeDetailBinding;", "getBinding", "()Lcom/moneyfarm/databinding/ScreenTradeDetailBinding;", "setBinding", "(Lcom/moneyfarm/databinding/ScreenTradeDetailBinding;)V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class TradeDetailFragment extends MfAbsFragment {
        public ScreenTradeDetailBinding binding;

        /* renamed from: entry$delegate, reason: from kotlin metadata */
        private final Lazy entry = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.activities.trade.TradeDetailActivity$TradeDetailFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Entry.EntriesGroup entry_delegate$lambda$0;
                entry_delegate$lambda$0 = TradeDetailActivity.TradeDetailFragment.entry_delegate$lambda$0(TradeDetailActivity.TradeDetailFragment.this);
                return entry_delegate$lambda$0;
            }
        });

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* compiled from: TradeDetailActivity.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ActivityData.Reason.values().length];
                try {
                    iArr[ActivityData.Reason.AssetTransfer.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ActivityData.Reason.CorporateAction.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ActivityData.Reason.MarketOrder.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ActivityData.Reason.Other.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* compiled from: TradeDetailActivity.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/activities/trade/TradeDetailActivity$TradeDetailFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/activities/trade/TradeDetailActivity$TradeDetailFragment;", "entry", "Lcom/moneyfarm/sections/activities/models/Entry$EntriesGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final TradeDetailFragment newInstance(Entry.EntriesGroup entry) {
                Intrinsics.checkNotNullParameter(entry, "entry");
                Bundle bundle = new Bundle();
                bundle.putSerializable(TradeDetailActivity.PARAM_ENTRY, entry);
                TradeDetailFragment tradeDetailFragment = new TradeDetailFragment();
                tradeDetailFragment.setArguments(bundle);
                return tradeDetailFragment;
            }
        }

        @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
        public TrackableScreen getTrackableScreen() {
            return TrackableScreen.UnknownScreen;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Entry.EntriesGroup entry_delegate$lambda$0(TradeDetailFragment tradeDetailFragment) {
            Object obj;
            Bundle arguments = tradeDetailFragment.getArguments();
            if (arguments != null) {
                if (Build.VERSION.SDK_INT >= 33) {
                    obj = arguments.getSerializable(TradeDetailActivity.PARAM_ENTRY, Entry.EntriesGroup.class);
                } else {
                    Object serializable = arguments.getSerializable(TradeDetailActivity.PARAM_ENTRY);
                    if (!(serializable instanceof Entry.EntriesGroup)) {
                        serializable = null;
                    }
                    obj = (Serializable) ((Entry.EntriesGroup) serializable);
                }
                Entry.EntriesGroup entriesGroup = (Entry.EntriesGroup) obj;
                if (entriesGroup != null) {
                    return entriesGroup;
                }
            }
            throw new IllegalStateException("Extra is null");
        }

        private final Entry.EntriesGroup getEntry() {
            return (Entry.EntriesGroup) this.entry.getValue();
        }

        public final ScreenTradeDetailBinding getBinding() {
            ScreenTradeDetailBinding screenTradeDetailBinding = this.binding;
            if (screenTradeDetailBinding != null) {
                return screenTradeDetailBinding;
            }
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            return null;
        }

        public final void setBinding(ScreenTradeDetailBinding screenTradeDetailBinding) {
            Intrinsics.checkNotNullParameter(screenTradeDetailBinding, "<set-?>");
            this.binding = screenTradeDetailBinding;
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            ScreenTradeDetailBinding inflate = ScreenTradeDetailBinding.inflate(inflater, container, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            setBinding(inflate);
            ConstraintLayout root = getBinding().getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            return onInflateView(root);
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(View view, Bundle savedInstanceState) {
            List build;
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            MfAbsFragment.setupToolbar$default(this, MfS.INSTANCE.m12700smithersCeaDx_A(getEntry().getCategory().getDetailsTitle(), new MfSParam[0]), false, 2, null);
            ActivityData activityData = (ActivityData) CollectionsKt.firstOrNull((List) getEntry().getActivities());
            ActivityData.Reason reason = activityData != null ? activityData.getReason() : null;
            int i = reason == null ? -1 : WhenMappings.$EnumSwitchMapping$0[reason.ordinal()];
            if (i != -1) {
                if (i == 1) {
                    build = CollectionsKt.listOf((Object[]) new TradeDetailsSection[]{new TradeDetailsSection.Header.WithAmount(String.valueOf(getEntry().getSubtitle()), TradeDetailActivity.INSTANCE.getFormattedDate(getEntry()), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12916getActivityDetailHeadlineAssetTransferValueJxLJQgU(), new MfSParam[0]), getEntry().getAmountFormatted()), new TradeDetailsSection.Trades(null, getEntry().getActivities())});
                } else if (i == 2) {
                    build = TradeDetailActivity.INSTANCE.isBondMaturityGroup(getEntry()) ? TradeDetailActivity.INSTANCE.buildBondMaturitySections(getEntry()) : TradeDetailActivity.INSTANCE.buildCorporateActionSections(getEntry());
                } else if (i != 3 && i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                getBinding().recyclerViewData.setAdapter(new TradeDetailsAdapter(build));
            }
            List createListBuilder = CollectionsKt.createListBuilder();
            createListBuilder.add(new TradeDetailsSection.Header.WithBoughtAndSold(String.valueOf(getEntry().getSubtitle()), TradeDetailActivity.INSTANCE.getFormattedDate(getEntry()), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12917getActivityDetailHeadlineBuyJxLJQgU(), new MfSParam[0]), getEntry().getPurchasedAmountFormatted(), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12921getActivityDetailHeadlineSellJxLJQgU(), new MfSParam[0]), getEntry().getSoldAmountFormatted()));
            List<ActivityData> activities = getEntry().getActivities();
            if (!(activities instanceof Collection) || !activities.isEmpty()) {
                Iterator<T> it = activities.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (((ActivityData) it.next()).getSide() == ActivityData.Side.Buy) {
                        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12926getActivityDetailTradeBuyJxLJQgU(), new MfSParam[0]);
                        List<ActivityData> activities2 = getEntry().getActivities();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : activities2) {
                            if (((ActivityData) obj).getSide() == ActivityData.Side.Buy) {
                                arrayList.add(obj);
                            }
                        }
                        createListBuilder.add(new TradeDetailsSection.Trades(m12700smithersCeaDx_A, arrayList));
                    }
                }
            }
            List<ActivityData> activities3 = getEntry().getActivities();
            if (!(activities3 instanceof Collection) || !activities3.isEmpty()) {
                Iterator<T> it2 = activities3.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (((ActivityData) it2.next()).getSide() == ActivityData.Side.Sell) {
                        String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12932getActivityDetailTradeSellJxLJQgU(), new MfSParam[0]);
                        List<ActivityData> activities4 = getEntry().getActivities();
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : activities4) {
                            if (((ActivityData) obj2).getSide() == ActivityData.Side.Sell) {
                                arrayList2.add(obj2);
                            }
                        }
                        createListBuilder.add(new TradeDetailsSection.Trades(m12700smithersCeaDx_A2, arrayList2));
                    }
                }
            }
            build = CollectionsKt.build(createListBuilder);
            getBinding().recyclerViewData.setAdapter(new TradeDetailsAdapter(build));
        }
    }
}
