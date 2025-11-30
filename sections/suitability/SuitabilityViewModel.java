package com.moneyfarm.sections.suitability;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleCompat;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentActivity;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.models.UiModelCta;
import com.salesforce.marketingcloud.UrlHandler;
import defpackage.isNotAttached;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SuitabilityViewModel.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0011\u0012B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/suitability/SuitabilityViewModel;", "Lcom/moneyfarm/MfViewModel;", "arguments", "Landroid/os/Bundle;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "<init>", "(Landroid/os/Bundle;Lcom/moneyfarm/ds/delegators/AppRouter;)V", "getUiState", "Lcom/moneyfarm/sections/suitability/SuitabilityViewModel$UiState;", "onEuTaxonomyInfo", "", "onAction", "context", "Landroid/content/Context;", UrlHandler.ACTION, "Lcom/moneyfarm/ui/models/UiModelCta$Action;", "UiState", "SuitabilityAction", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class SuitabilityViewModel extends MfViewModel {
    public static final int $stable = 8;
    private final AppRouter appRouter;
    private final Bundle arguments;

    public SuitabilityViewModel(Bundle bundle, AppRouter appRouter) {
        Intrinsics.checkNotNullParameter(appRouter, "appRouter");
        this.arguments = bundle;
        this.appRouter = appRouter;
    }

    /* compiled from: SuitabilityViewModel.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001*BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\rHÆ\u0003Ji\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006+"}, d2 = {"Lcom/moneyfarm/sections/suitability/SuitabilityViewModel$UiState;", "", "toolbarTitle", "", "title", "introduction", "listHeader", "listItems", "", "Lcom/moneyfarm/sections/suitability/SuitabilityViewModel$UiState$ListItem;", "listFooter", "footer", "ctaReviewProfile", "Lcom/moneyfarm/ui/models/UiModelCta;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ui/models/UiModelCta;)V", "getToolbarTitle", "()Ljava/lang/String;", "getTitle", "getIntroduction", "getListHeader", "getListItems", "()Ljava/util/List;", "getListFooter", "getFooter", "getCtaReviewProfile", "()Lcom/moneyfarm/ui/models/UiModelCta;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "ListItem", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class UiState {
        public static final int $stable = 8;
        private final UiModelCta ctaReviewProfile;
        private final String footer;
        private final String introduction;
        private final String listFooter;
        private final String listHeader;
        private final List<ListItem> listItems;
        private final String title;
        private final String toolbarTitle;

        public static /* synthetic */ UiState copy$default(UiState uiState, String str, String str2, String str3, String str4, List list, String str5, String str6, UiModelCta uiModelCta, int i, Object obj) {
            if ((i & 1) != 0) {
                str = uiState.toolbarTitle;
            }
            if ((i & 2) != 0) {
                str2 = uiState.title;
            }
            if ((i & 4) != 0) {
                str3 = uiState.introduction;
            }
            if ((i & 8) != 0) {
                str4 = uiState.listHeader;
            }
            if ((i & 16) != 0) {
                list = uiState.listItems;
            }
            if ((i & 32) != 0) {
                str5 = uiState.listFooter;
            }
            if ((i & 64) != 0) {
                str6 = uiState.footer;
            }
            if ((i & 128) != 0) {
                uiModelCta = uiState.ctaReviewProfile;
            }
            String str7 = str6;
            UiModelCta uiModelCta2 = uiModelCta;
            List list2 = list;
            String str8 = str5;
            return uiState.copy(str, str2, str3, str4, list2, str8, str7, uiModelCta2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getToolbarTitle() {
            return this.toolbarTitle;
        }

        /* renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component3, reason: from getter */
        public final String getIntroduction() {
            return this.introduction;
        }

        /* renamed from: component4, reason: from getter */
        public final String getListHeader() {
            return this.listHeader;
        }

        public final List<ListItem> component5() {
            return this.listItems;
        }

        /* renamed from: component6, reason: from getter */
        public final String getListFooter() {
            return this.listFooter;
        }

        /* renamed from: component7, reason: from getter */
        public final String getFooter() {
            return this.footer;
        }

        /* renamed from: component8, reason: from getter */
        public final UiModelCta getCtaReviewProfile() {
            return this.ctaReviewProfile;
        }

        public final UiState copy(String toolbarTitle, String title, String introduction, String listHeader, List<ListItem> listItems, String listFooter, String footer, UiModelCta ctaReviewProfile) {
            Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(listItems, "listItems");
            return new UiState(toolbarTitle, title, introduction, listHeader, listItems, listFooter, footer, ctaReviewProfile);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UiState)) {
                return false;
            }
            UiState uiState = (UiState) other;
            return Intrinsics.areEqual(this.toolbarTitle, uiState.toolbarTitle) && Intrinsics.areEqual(this.title, uiState.title) && Intrinsics.areEqual(this.introduction, uiState.introduction) && Intrinsics.areEqual(this.listHeader, uiState.listHeader) && Intrinsics.areEqual(this.listItems, uiState.listItems) && Intrinsics.areEqual(this.listFooter, uiState.listFooter) && Intrinsics.areEqual(this.footer, uiState.footer) && Intrinsics.areEqual(this.ctaReviewProfile, uiState.ctaReviewProfile);
        }

        public int hashCode() {
            int hashCode = ((this.toolbarTitle.hashCode() * 31) + this.title.hashCode()) * 31;
            String str = this.introduction;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.listHeader;
            int hashCode3 = (((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.listItems.hashCode()) * 31;
            String str3 = this.listFooter;
            int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.footer;
            int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            UiModelCta uiModelCta = this.ctaReviewProfile;
            return hashCode5 + (uiModelCta != null ? uiModelCta.hashCode() : 0);
        }

        public String toString() {
            return "UiState(toolbarTitle=" + this.toolbarTitle + ", title=" + this.title + ", introduction=" + this.introduction + ", listHeader=" + this.listHeader + ", listItems=" + this.listItems + ", listFooter=" + this.listFooter + ", footer=" + this.footer + ", ctaReviewProfile=" + this.ctaReviewProfile + ")";
        }

        public UiState(String toolbarTitle, String title, String str, String str2, List<ListItem> listItems, String str3, String str4, UiModelCta uiModelCta) {
            Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(listItems, "listItems");
            this.toolbarTitle = toolbarTitle;
            this.title = title;
            this.introduction = str;
            this.listHeader = str2;
            this.listItems = listItems;
            this.listFooter = str3;
            this.footer = str4;
            this.ctaReviewProfile = uiModelCta;
        }

        public final String getToolbarTitle() {
            return this.toolbarTitle;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getIntroduction() {
            return this.introduction;
        }

        public final String getListHeader() {
            return this.listHeader;
        }

        public final List<ListItem> getListItems() {
            return this.listItems;
        }

        public final String getListFooter() {
            return this.listFooter;
        }

        public final String getFooter() {
            return this.footer;
        }

        public final UiModelCta getCtaReviewProfile() {
            return this.ctaReviewProfile;
        }

        /* compiled from: SuitabilityViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/suitability/SuitabilityViewModel$UiState$ListItem;", "", "label", "", "icon", "Lcom/moneyfarm/ds/IconInterface;", "iconColorRes", "", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/ds/IconInterface;I)V", "getLabel", "()Ljava/lang/String;", "getIcon", "()Lcom/moneyfarm/ds/IconInterface;", "getIconColorRes", "()I", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class ListItem {
            public static final int $stable = 8;
            private final IconInterface icon;
            private final int iconColorRes;
            private final String label;

            public static /* synthetic */ ListItem copy$default(ListItem listItem, String str, IconInterface iconInterface, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = listItem.label;
                }
                if ((i2 & 2) != 0) {
                    iconInterface = listItem.icon;
                }
                if ((i2 & 4) != 0) {
                    i = listItem.iconColorRes;
                }
                return listItem.copy(str, iconInterface, i);
            }

            /* renamed from: component1, reason: from getter */
            public final String getLabel() {
                return this.label;
            }

            /* renamed from: component2, reason: from getter */
            public final IconInterface getIcon() {
                return this.icon;
            }

            /* renamed from: component3, reason: from getter */
            public final int getIconColorRes() {
                return this.iconColorRes;
            }

            public final ListItem copy(String label, IconInterface icon, int iconColorRes) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(icon, "icon");
                return new ListItem(label, icon, iconColorRes);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ListItem)) {
                    return false;
                }
                ListItem listItem = (ListItem) other;
                return Intrinsics.areEqual(this.label, listItem.label) && Intrinsics.areEqual(this.icon, listItem.icon) && this.iconColorRes == listItem.iconColorRes;
            }

            public int hashCode() {
                return (((this.label.hashCode() * 31) + this.icon.hashCode()) * 31) + Integer.hashCode(this.iconColorRes);
            }

            public String toString() {
                return "ListItem(label=" + this.label + ", icon=" + this.icon + ", iconColorRes=" + this.iconColorRes + ")";
            }

            public ListItem(String label, IconInterface icon, int i) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(icon, "icon");
                this.label = label;
                this.icon = icon;
                this.iconColorRes = i;
            }

            public final IconInterface getIcon() {
                return this.icon;
            }

            public final int getIconColorRes() {
                return this.iconColorRes;
            }

            public final String getLabel() {
                return this.label;
            }
        }
    }

    public final UiState getUiState() {
        String str;
        String str2;
        ArrayList emptyList;
        String string;
        String string2;
        String string3;
        Boolean[] boolArr;
        String[] strArr;
        String str3;
        String str4;
        String smithers;
        HugeIcons icon;
        int i;
        String string4;
        String string5;
        String string6;
        String string7;
        Bundle bundle = this.arguments;
        String str5 = (bundle == null || (string7 = bundle.getString(SuitabilityActivity.PARAM_TOOLBAR_TITLE)) == null) ? "" : string7;
        Bundle bundle2 = this.arguments;
        String str6 = (bundle2 == null || (string6 = bundle2.getString(SuitabilityActivity.PARAM_TITLE)) == null) ? "" : string6;
        Bundle bundle3 = this.arguments;
        int i2 = 1;
        String smithers2 = (bundle3 == null || (string5 = bundle3.getString(SuitabilityActivity.PARAM_INTRODUCTION_KEY)) == null) ? null : MfS.INSTANCE.smithers(string5, new MfSParam(MfSParam.Key.RemainingTimeHorizon.INSTANCE, this.arguments.getString(SuitabilityActivity.PARAM_INTRODUCTION_YEARS)));
        Bundle bundle4 = this.arguments;
        String smithers3 = (bundle4 == null || (string4 = bundle4.getString(SuitabilityActivity.PARAM_LIST_HEADER_KEY)) == null) ? null : MfS.INSTANCE.smithers(string4, new MfSParam[0]);
        Bundle bundle5 = this.arguments;
        if (bundle5 == null) {
            bundle5 = BundleKt.bundleOf();
        }
        ArrayList parcelableArrayList = BundleCompat.getParcelableArrayList(bundle5, SuitabilityActivity.PARAM_LIST_ITEMS_STATUSES, Boolean.TYPE);
        if (parcelableArrayList != null && (boolArr = (Boolean[]) parcelableArrayList.toArray(new Boolean[0])) != null) {
            Bundle bundle6 = this.arguments;
            if (bundle6 == null) {
                bundle6 = BundleKt.bundleOf();
            }
            ArrayList parcelableArrayList2 = BundleCompat.getParcelableArrayList(bundle6, SuitabilityActivity.PARAM_LIST_ITEMS_KEYS, String.class);
            if (parcelableArrayList2 == null || (strArr = (String[]) parcelableArrayList2.toArray(new String[0])) == null) {
                strArr = new String[0];
            }
            List zip = ArraysKt.zip(boolArr, strArr);
            if (zip != null) {
                List<Pair> list = zip;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (Pair pair : list) {
                    if (CollectionsKt.listOf((Object[]) new String[]{MfSSmithersKey.INSTANCE.m17293xadec1dac(), MfSSmithersKey.INSTANCE.m17294xd6cefaf3(), MfSSmithersKey.INSTANCE.m17295getSustainabilityPreferencesListMarkdownCheck3EsgInLineJxLJQgU(), MfSSmithersKey.INSTANCE.m17296xc529166c()}).contains(pair.getSecond())) {
                        MfS.Companion companion = MfS.INSTANCE;
                        String str7 = (String) pair.getSecond();
                        MfSParam[] mfSParamArr = new MfSParam[i2];
                        str3 = smithers2;
                        str4 = str5;
                        mfSParamArr[0] = new MfSParam(MfSParam.Key.Link.INSTANCE, "[" + MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17298getSustainabilityPreferencesListMarkdownLinkEuTaxonomyJxLJQgU(), new MfSParam[0]) + "](fakeLink/sustainability/euTaxonomy)");
                        smithers = companion.smithers(str7, mfSParamArr);
                    } else {
                        str3 = smithers2;
                        str4 = str5;
                        smithers = MfS.INSTANCE.smithers((String) pair.getSecond(), new MfSParam[0]);
                    }
                    if (((Boolean) pair.getFirst()).booleanValue()) {
                        icon = HugeIcons.INSTANCE.getIcon("tick-02");
                    } else {
                        icon = HugeIcons.INSTANCE.getIcon("cancel-01");
                    }
                    HugeIcons hugeIcons = icon;
                    if (((Boolean) pair.getFirst()).booleanValue()) {
                        i = R.color.TextLabelPositive;
                    } else {
                        i = R.color.TextLabelLight;
                    }
                    arrayList.add(new UiState.ListItem(smithers, hugeIcons, i));
                    str5 = str4;
                    smithers2 = str3;
                    i2 = 1;
                }
                str = smithers2;
                str2 = str5;
                emptyList = arrayList;
                List list2 = emptyList;
                Bundle bundle7 = this.arguments;
                String smithers4 = (bundle7 != null || (string3 = bundle7.getString(SuitabilityActivity.PARAM_LIST_FOOTER_KEY)) == null) ? null : MfS.INSTANCE.smithers(string3, new MfSParam[0]);
                Bundle bundle8 = this.arguments;
                String smithers5 = (bundle8 != null || (string2 = bundle8.getString(SuitabilityActivity.PARAM_FOOTER_KEY)) == null) ? null : MfS.INSTANCE.smithers(string2, new MfSParam[0]);
                Bundle bundle9 = this.arguments;
                return new UiState(str2, str6, str, smithers3, list2, smithers4, smithers5, (bundle9 != null || (string = bundle9.getString(SuitabilityActivity.PARAM_CTA_REVIEW_PROFILE_KEY)) == null) ? null : new UiModelCta(ButtonSimple.Style.Secondary.INSTANCE, MfS.INSTANCE.smithers(string, new MfSParam[0]), SuitabilityAction.NavigateToAdviceCentre.INSTANCE));
            }
        }
        str = smithers2;
        str2 = str5;
        emptyList = CollectionsKt.emptyList();
        List list22 = emptyList;
        Bundle bundle72 = this.arguments;
        if (bundle72 != null) {
        }
        Bundle bundle82 = this.arguments;
        if (bundle82 != null) {
        }
        Bundle bundle92 = this.arguments;
        return new UiState(str2, str6, str, smithers3, list22, smithers4, smithers5, (bundle92 != null || (string = bundle92.getString(SuitabilityActivity.PARAM_CTA_REVIEW_PROFILE_KEY)) == null) ? null : new UiModelCta(ButtonSimple.Style.Secondary.INSTANCE, MfS.INSTANCE.smithers(string, new MfSParam[0]), SuitabilityAction.NavigateToAdviceCentre.INSTANCE));
    }

    public final void onEuTaxonomyInfo() {
        MfViewModel.showBottomSheet$default(this, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17278getSustainabilityInfoEuTaxonomyTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17277getSustainabilityInfoEuTaxonomyMarkdownJxLJQgU(), new MfSParam[0]), 0, null, null, MfViewModel.BottomSheetUI.Type.WrapContent, null, null, 220, null);
    }

    public final void onAction(Context context, UiModelCta.Action action) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(action, "action");
        if (!(action instanceof SuitabilityAction)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        SuitabilityAction suitabilityAction = (SuitabilityAction) action;
        if (suitabilityAction instanceof SuitabilityAction.ContactUs) {
            getMAppRouterNavigationLiveEvent().postValue(new AppRoute.ModalRouteContactUs(ContactUsBottomSheet.Holder.Generic, null, AppRoute.ModalRouteContactUs.CALL_REASON_REVIEW_PROFILE, false, 10, null));
            return;
        }
        if (!(suitabilityAction instanceof SuitabilityAction.NavigateToAdviceCentre)) {
            throw new NoWhenBranchMatchedException();
        }
        getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToAdviceCentre());
        FragmentActivity parentFragmentActivity = isNotAttached.getParentFragmentActivity(context);
        if (parentFragmentActivity != null) {
            parentFragmentActivity.finish();
        }
    }

    /* compiled from: SuitabilityViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/suitability/SuitabilityViewModel$SuitabilityAction;", "Lcom/moneyfarm/ui/models/UiModelCta$Action;", "ContactUs", "NavigateToAdviceCentre", "Lcom/moneyfarm/sections/suitability/SuitabilityViewModel$SuitabilityAction$ContactUs;", "Lcom/moneyfarm/sections/suitability/SuitabilityViewModel$SuitabilityAction$NavigateToAdviceCentre;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public interface SuitabilityAction extends UiModelCta.Action {

        /* compiled from: SuitabilityViewModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/suitability/SuitabilityViewModel$SuitabilityAction$ContactUs;", "Lcom/moneyfarm/sections/suitability/SuitabilityViewModel$SuitabilityAction;", "<init>", "()V", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class ContactUs implements SuitabilityAction {
            public static final int $stable = 0;
            public static final ContactUs INSTANCE = new ContactUs();
            public static final Parcelable.Creator<ContactUs> CREATOR = new Creator();

            /* compiled from: SuitabilityViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes11.dex */
            public static final class Creator implements Parcelable.Creator<ContactUs> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final ContactUs createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return ContactUs.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final ContactUs[] newArray(int i) {
                    return new ContactUs[i];
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ContactUs)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1733237864;
            }

            public String toString() {
                return "ContactUs";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }

            private ContactUs() {
            }
        }

        /* compiled from: SuitabilityViewModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/suitability/SuitabilityViewModel$SuitabilityAction$NavigateToAdviceCentre;", "Lcom/moneyfarm/sections/suitability/SuitabilityViewModel$SuitabilityAction;", "<init>", "()V", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class NavigateToAdviceCentre implements SuitabilityAction {
            public static final int $stable = 0;
            public static final NavigateToAdviceCentre INSTANCE = new NavigateToAdviceCentre();
            public static final Parcelable.Creator<NavigateToAdviceCentre> CREATOR = new Creator();

            /* compiled from: SuitabilityViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes11.dex */
            public static final class Creator implements Parcelable.Creator<NavigateToAdviceCentre> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final NavigateToAdviceCentre createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return NavigateToAdviceCentre.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final NavigateToAdviceCentre[] newArray(int i) {
                    return new NavigateToAdviceCentre[i];
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NavigateToAdviceCentre)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1719071125;
            }

            public String toString() {
                return "NavigateToAdviceCentre";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }

            private NavigateToAdviceCentre() {
            }
        }
    }
}
