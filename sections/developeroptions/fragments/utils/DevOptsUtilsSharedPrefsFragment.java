package com.moneyfarm.sections.developeroptions.fragments.utils;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.snackbar.Snackbar;
import com.moneyfarm.R;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import com.moneyfarm.sections.developeroptions.fragments.utils.DevOptsUtilsSharedPrefsFragment;
import com.moneyfarm.ui.SelectionBaseView;
import defpackage.TYPE_HEADER;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;

/* compiled from: DevOptsUtilsSharedPrefsFragment.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0012\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/utils/DevOptsUtilsSharedPrefsFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "preferencesManager", "Lcom/moneyfarm/core/utils/PreferencesManager;", "getPreferencesManager", "()Lcom/moneyfarm/core/utils/PreferencesManager;", "preferencesManager$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "Preference", "ViewHolderItem", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DevOptsUtilsSharedPrefsFragment extends Fragment {
    public static final int $stable = 8;

    /* renamed from: preferencesManager$delegate, reason: from kotlin metadata */
    private final Lazy preferencesManager;

    /* JADX WARN: Multi-variable type inference failed */
    public DevOptsUtilsSharedPrefsFragment() {
        final DevOptsUtilsSharedPrefsFragment devOptsUtilsSharedPrefsFragment = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.preferencesManager = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<PreferencesManager>() { // from class: com.moneyfarm.sections.developeroptions.fragments.utils.DevOptsUtilsSharedPrefsFragment$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [com.moneyfarm.core.utils.PreferencesManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final PreferencesManager invoke() {
                ComponentCallbacks componentCallbacks = devOptsUtilsSharedPrefsFragment;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(PreferencesManager.class), qualifier, objArr);
            }
        });
    }

    public final PreferencesManager getPreferencesManager() {
        return (PreferencesManager) this.preferencesManager.getValue();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: DevOptsUtilsSharedPrefsFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/utils/DevOptsUtilsSharedPrefsFragment$Preference;", "", "text", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getText", "()Ljava/lang/String;", "ESGBannerDismissed", "ISABannerDismissed", "ISACashBannerDismissed", "JISABannerDismissed", "LiquidityPlusBannerDismissed", "RecurringInvestmentDismissed", "PerformanceFeatureAlertDismissed", "StoryHintDismissed", "ThematicInvestingBannerDismissed", "LifeInsuranceBannerDismissed", "ShareInvestingBannerDismissed", "AdviceAndExecutionBannerDismissed", "LatestArticleWatchedAt", "LastMfaDeviceEnroll", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Preference {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Preference[] $VALUES;
        private final String text;
        public static final Preference ESGBannerDismissed = new Preference("ESGBannerDismissed", 0, "ESG banner dismissed");
        public static final Preference ISABannerDismissed = new Preference("ISABannerDismissed", 1, "ISA countdown banner dismissed");
        public static final Preference ISACashBannerDismissed = new Preference("ISACashBannerDismissed", 2, "ISA Cash banner dismissed");
        public static final Preference JISABannerDismissed = new Preference("JISABannerDismissed", 3, "JISA banner dismissed");
        public static final Preference LiquidityPlusBannerDismissed = new Preference("LiquidityPlusBannerDismissed", 4, "Liquidity+ banner dismissed");
        public static final Preference RecurringInvestmentDismissed = new Preference("RecurringInvestmentDismissed", 5, "Recurring investment banner dismissed");
        public static final Preference PerformanceFeatureAlertDismissed = new Preference("PerformanceFeatureAlertDismissed", 6, "Performance feature alert dismissed");
        public static final Preference StoryHintDismissed = new Preference("StoryHintDismissed", 7, "Story hint dismissed");
        public static final Preference ThematicInvestingBannerDismissed = new Preference("ThematicInvestingBannerDismissed", 8, "Thematic investing banner dismissed");
        public static final Preference LifeInsuranceBannerDismissed = new Preference("LifeInsuranceBannerDismissed", 9, "Life insurance banner dismissed");
        public static final Preference ShareInvestingBannerDismissed = new Preference("ShareInvestingBannerDismissed", 10, "Share investing banner dismissed");
        public static final Preference AdviceAndExecutionBannerDismissed = new Preference("AdviceAndExecutionBannerDismissed", 11, "Advice and execution banner dismissed");
        public static final Preference LatestArticleWatchedAt = new Preference("LatestArticleWatchedAt", 12, "Latest article watched at");
        public static final Preference LastMfaDeviceEnroll = new Preference("LastMfaDeviceEnroll", 13, "Last MFA Device enroll prompt");

        private static final /* synthetic */ Preference[] $values() {
            return new Preference[]{ESGBannerDismissed, ISABannerDismissed, ISACashBannerDismissed, JISABannerDismissed, LiquidityPlusBannerDismissed, RecurringInvestmentDismissed, PerformanceFeatureAlertDismissed, StoryHintDismissed, ThematicInvestingBannerDismissed, LifeInsuranceBannerDismissed, ShareInvestingBannerDismissed, AdviceAndExecutionBannerDismissed, LatestArticleWatchedAt, LastMfaDeviceEnroll};
        }

        public static EnumEntries<Preference> getEntries() {
            return $ENTRIES;
        }

        public static Preference valueOf(String str) {
            return (Preference) Enum.valueOf(Preference.class, str);
        }

        public static Preference[] values() {
            return (Preference[]) $VALUES.clone();
        }

        private Preference(String str, int i, String str2) {
            this.text = str2;
        }

        public final String getText() {
            return this.text;
        }

        static {
            Preference[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: DevOptsUtilsSharedPrefsFragment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/utils/DevOptsUtilsSharedPrefsFragment$ViewHolderItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "setItem", "", "item", "Lcom/moneyfarm/sections/developeroptions/fragments/utils/DevOptsUtilsSharedPrefsFragment$Preference;", "preferencesManager", "Lcom/moneyfarm/core/utils/PreferencesManager;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class ViewHolderItem extends RecyclerView.ViewHolder {
        public static final int $stable = 8;

        /* compiled from: DevOptsUtilsSharedPrefsFragment.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Preference.values().length];
                try {
                    iArr[Preference.ESGBannerDismissed.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Preference.ISABannerDismissed.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Preference.ISACashBannerDismissed.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Preference.JISABannerDismissed.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[Preference.LiquidityPlusBannerDismissed.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[Preference.RecurringInvestmentDismissed.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[Preference.PerformanceFeatureAlertDismissed.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[Preference.StoryHintDismissed.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[Preference.ThematicInvestingBannerDismissed.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[Preference.LatestArticleWatchedAt.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[Preference.LifeInsuranceBannerDismissed.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[Preference.ShareInvestingBannerDismissed.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[Preference.AdviceAndExecutionBannerDismissed.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr[Preference.LastMfaDeviceEnroll.ordinal()] = 14;
                } catch (NoSuchFieldError unused14) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public ViewHolderItem(Context context) {
            super(r1);
            Intrinsics.checkNotNullParameter(context, "context");
            SelectionBaseView selectionBaseView = new SelectionBaseView(context, null, 0, 6, null);
            MarkdownView markdownView = new MarkdownView(context, null, 2, null);
            isNotAttached.setupPadding(markdownView, Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin12), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin12));
            selectionBaseView.setContent(markdownView);
            View view = this.itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.moneyfarm.ui.SelectionBaseView");
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            TYPE_HEADER.setRecyclerViewLayoutParams(itemView);
            View findViewById = this.itemView.findViewById(R.id.ui_component_selection_view_container);
            if (findViewById != null) {
                isNotAttached.setupPadding(findViewById, Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin12), Integer.valueOf(R.dimen.CommonMargin0));
            }
            View itemView2 = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
            isNotAttached.setupMargins(itemView2, Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin4), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin4));
        }

        public final void setItem(final Preference item, final PreferencesManager preferencesManager) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(preferencesManager, "preferencesManager");
            View view = this.itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.moneyfarm.ui.SelectionBaseView");
            View content = ((SelectionBaseView) view).getContent();
            Intrinsics.checkNotNull(content, "null cannot be cast to non-null type com.moneyfarm.ds.components.MarkdownView");
            MarkdownView.setText$default((MarkdownView) content, item.getText(), null, null, 6, null);
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.utils.DevOptsUtilsSharedPrefsFragment$ViewHolderItem$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    DevOptsUtilsSharedPrefsFragment.ViewHolderItem.setItem$lambda$5$lambda$4(DevOptsUtilsSharedPrefsFragment.Preference.this, preferencesManager, view2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setItem$lambda$5$lambda$4(final Preference preference, final PreferencesManager preferencesManager, View view) {
            Snackbar.make(view, "Do you want to remove the preference for \"" + preference.getText() + "\"?", 0).setAction("Remove", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.utils.DevOptsUtilsSharedPrefsFragment$ViewHolderItem$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    DevOptsUtilsSharedPrefsFragment.ViewHolderItem.setItem$lambda$5$lambda$4$lambda$3(DevOptsUtilsSharedPrefsFragment.Preference.this, preferencesManager, view2);
                }
            }).show();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setItem$lambda$5$lambda$4$lambda$3(Preference preference, PreferencesManager preferencesManager, View view) {
            switch (WhenMappings.$EnumSwitchMapping$0[preference.ordinal()]) {
                case 1:
                    preferencesManager.removeESGBannerCardDismissed();
                    return;
                case 2:
                    preferencesManager.setISABannerNotDismissed();
                    return;
                case 3:
                    preferencesManager.removeIsaCashBannerDismissed();
                    return;
                case 4:
                    preferencesManager.removeJisaBannerDismissed();
                    return;
                case 5:
                    preferencesManager.removeLiquidityPlusBannerDismissed();
                    return;
                case 6:
                    preferencesManager.removeRecurringInvestmentCardDismissed();
                    return;
                case 7:
                    preferencesManager.removePerformanceFeatureAlertDismissed();
                    return;
                case 8:
                    preferencesManager.removeStoryHintDismissed();
                    return;
                case 9:
                    preferencesManager.removeThematicInvestingBannerDismissed();
                    return;
                case 10:
                    preferencesManager.removeDateLatestArticleWatched();
                    return;
                case 11:
                    preferencesManager.removeLifeInsuranceBannerDismissed();
                    return;
                case 12:
                    preferencesManager.removeShareInvestingBannerDismissed();
                    return;
                case 13:
                    preferencesManager.removeAdviceAndExecutionBannerDismissed();
                    return;
                case 14:
                    preferencesManager.removeLastMfaDeviceEnrollPrompt();
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (container == null) {
            return null;
        }
        DeveloperOptionsActivity.Mode mode = DeveloperOptionsActivity.Mode.SharedPreferences;
        RecyclerView recyclerView = new RecyclerView(container.getContext());
        isNotAttached.setupPadding(recyclerView, Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin12), Integer.valueOf(R.dimen.CommonMargin0), Integer.valueOf(R.dimen.CommonMargin12));
        recyclerView.setClipToPadding(false);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        recyclerView.setAdapter(new RecyclerView.Adapter<RecyclerView.ViewHolder>() { // from class: com.moneyfarm.sections.developeroptions.fragments.utils.DevOptsUtilsSharedPrefsFragment$onCreateView$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                return new DevOptsUtilsSharedPrefsFragment.ViewHolderItem(context);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                ((DevOptsUtilsSharedPrefsFragment.ViewHolderItem) holder).setItem((DevOptsUtilsSharedPrefsFragment.Preference) DevOptsUtilsSharedPrefsFragment.Preference.getEntries().get(position), DevOptsUtilsSharedPrefsFragment.this.getPreferencesManager());
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: getItemCount */
            public int getGlobalSize() {
                return DevOptsUtilsSharedPrefsFragment.Preference.getEntries().size();
            }
        });
        Unit unit = Unit.INSTANCE;
        return DeveloperOptionsActivity.INSTANCE.setupView(this, mode, inflater, container, recyclerView);
    }
}
