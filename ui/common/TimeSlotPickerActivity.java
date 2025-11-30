package com.moneyfarm.ui.common;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.databinding.UiComponentScreenFormPageActivityBinding;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CellSelectionDetailed;
import com.moneyfarm.ui.HeaderBaseMarkdown;
import com.moneyfarm.ui.ScreenFormPage;
import com.moneyfarm.ui.common.TimeSlotPickerActivity;
import com.moneyfarm.utils.MfTimeUtil;
import com.rudderstack.android.sdk.core.MessageType;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TimeSlotPickerActivity.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0002\t\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\b\u0010\b\u001a\u00020\u0005H\u0014¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/ui/common/TimeSlotPickerActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onPause", "Companion", "TimeSlotPickerFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class TimeSlotPickerActivity extends MfAbsPinActivity {
    private static final String PARAM_BTN_CONFIRM = "PARAM_BTN_CONFIRM";
    private static final String PARAM_TITLE = "PARAM_TITLE";
    private static String sCurrentItem;
    private static Function1<? super String, Unit> sOnItemSelected;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static List<String> sItems = CollectionsKt.emptyList();

    /* compiled from: TimeSlotPickerActivity.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JN\u0010\r\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0014\u0010\u0014\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\t0\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/ui/common/TimeSlotPickerActivity$Companion;", "", "<init>", "()V", "PARAM_TITLE", "", TimeSlotPickerActivity.PARAM_BTN_CONFIRM, "sOnItemSelected", "Lkotlin/Function1;", "", "sItems", "", "sCurrentItem", "launch", "context", "Landroid/content/Context;", "title", "btnConfirm", "items", "currentItem", "onItemSelected", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context, String title, String btnConfirm, List<String> items, String currentItem, Function1<? super String, Unit> onItemSelected) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(btnConfirm, "btnConfirm");
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(onItemSelected, "onItemSelected");
            TimeSlotPickerActivity.sItems = items;
            TimeSlotPickerActivity.sCurrentItem = currentItem;
            TimeSlotPickerActivity.sOnItemSelected = onItemSelected;
            if (context != null) {
                context.startActivity(new Intent(context, (Class<?>) TimeSlotPickerActivity.class).putExtra("PARAM_TITLE", title).putExtra(TimeSlotPickerActivity.PARAM_BTN_CONFIRM, btnConfirm));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        int i = R.id.mainContent;
        TimeSlotPickerFragment.Companion companion = TimeSlotPickerFragment.INSTANCE;
        String stringExtra = getIntent().getStringExtra("PARAM_TITLE");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = getIntent().getStringExtra(PARAM_BTN_CONFIRM);
        beginTransaction.replace(i, companion.newInstance(stringExtra, stringExtra2 != null ? stringExtra2 : "")).commitAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        finish();
    }

    /* compiled from: TimeSlotPickerActivity.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/ui/common/TimeSlotPickerActivity$TimeSlotPickerFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "setupItems", "", MessageType.PAGE, "Lcom/moneyfarm/ui/ScreenFormPage;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class TimeSlotPickerFragment extends MfAbsFragment {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* compiled from: TimeSlotPickerActivity.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Lcom/moneyfarm/ui/common/TimeSlotPickerActivity$TimeSlotPickerFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/ui/common/TimeSlotPickerActivity$TimeSlotPickerFragment;", "title", "", "btnConfirm", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final TimeSlotPickerFragment newInstance(String title, String btnConfirm) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(btnConfirm, "btnConfirm");
                Bundle bundle = new Bundle();
                bundle.putString("PARAM_TITLE", title);
                bundle.putString(TimeSlotPickerActivity.PARAM_BTN_CONFIRM, btnConfirm);
                TimeSlotPickerFragment timeSlotPickerFragment = new TimeSlotPickerFragment();
                timeSlotPickerFragment.setArguments(bundle);
                return timeSlotPickerFragment;
            }
        }

        @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
        public TrackableScreen getTrackableScreen() {
            return TrackableScreen.UnknownScreen;
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            UiComponentScreenFormPageActivityBinding inflate = UiComponentScreenFormPageActivityBinding.inflate(inflater, container, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            LinearLayout root = inflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            onInflateView(root);
            TimeSlotPickerFragment timeSlotPickerFragment = this;
            Bundle arguments = getArguments();
            MfAbsFragment.setupToolbar$default(timeSlotPickerFragment, arguments != null ? arguments.getString("PARAM_TITLE") : null, false, 2, null);
            HeaderBaseMarkdown.setPaddingRes$default(inflate.page.getMHeader(), null, Integer.valueOf(R.dimen.CommonMargin0), null, null, 13, null);
            ButtonSimple buttonSimple = inflate.btnConfirm;
            Bundle arguments2 = getArguments();
            ButtonSimple.setText$default(buttonSimple, arguments2 != null ? arguments2.getString(TimeSlotPickerActivity.PARAM_BTN_CONFIRM) : null, false, 2, null);
            inflate.btnConfirm.setVisibility(0);
            inflate.btnConfirm.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.common.TimeSlotPickerActivity$TimeSlotPickerFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TimeSlotPickerActivity.TimeSlotPickerFragment.onCreateView$lambda$0(TimeSlotPickerActivity.TimeSlotPickerFragment.this, view);
                }
            });
            ScreenFormPage page = inflate.page;
            Intrinsics.checkNotNullExpressionValue(page, "page");
            setupItems(page);
            LinearLayout root2 = inflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
            return root2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCreateView$lambda$0(TimeSlotPickerFragment timeSlotPickerFragment, View view) {
            Function1 function1 = TimeSlotPickerActivity.sOnItemSelected;
            if (function1 != null) {
                function1.invoke(TimeSlotPickerActivity.sCurrentItem);
            }
            FragmentActivity activity = timeSlotPickerFragment.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }

        private final void setupItems(final ScreenFormPage page) {
            View view = null;
            for (final String str : TimeSlotPickerActivity.sItems) {
                final CellSelectionDetailed addSelection = page.addSelection();
                addSelection.setText(MfStringUtils.INSTANCE.formatTimeShort(MfTimeUtil.INSTANCE.getDateWithServerTimeStamp(str)));
                addSelection.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.common.TimeSlotPickerActivity$TimeSlotPickerFragment$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        TimeSlotPickerActivity.TimeSlotPickerFragment.setupItems$lambda$2$lambda$1(str, page, addSelection, view2);
                    }
                });
                if (Intrinsics.areEqual(TimeSlotPickerActivity.sCurrentItem, str)) {
                    view = addSelection;
                }
            }
            page.selectWithRadioButton(view, true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setupItems$lambda$2$lambda$1(String str, ScreenFormPage screenFormPage, CellSelectionDetailed cellSelectionDetailed, View view) {
            Companion companion = TimeSlotPickerActivity.INSTANCE;
            TimeSlotPickerActivity.sCurrentItem = str;
            screenFormPage.selectWithRadioButton(cellSelectionDetailed, true);
        }
    }
}
