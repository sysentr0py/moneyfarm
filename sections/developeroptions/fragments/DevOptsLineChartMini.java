package com.moneyfarm.sections.developeroptions.fragments;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import com.moneyfarm.ui.ExpectedPerformanceChart;
import com.moneyfarm.ui.LineChartMini;
import com.moneyfarm.ui.PastPerformanceChart;
import com.onfido.android.sdk.capture.utils.yearclass.YearClass;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input;
import io.sentry.rrweb.RRWebVideoEvent;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;

/* compiled from: DevOptsLineChartMini.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u000f\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u001a\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsLineChartMini;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "chartViewPastPerformances", "Lcom/moneyfarm/ui/PastPerformanceChart;", "getChartViewPastPerformances", "()Lcom/moneyfarm/ui/PastPerformanceChart;", "chartViewPastPerformances$delegate", "Lkotlin/Lazy;", "chartViewExpectedPerformances", "Lcom/moneyfarm/ui/ExpectedPerformanceChart;", "getChartViewExpectedPerformances", "()Lcom/moneyfarm/ui/ExpectedPerformanceChart;", "chartViewExpectedPerformances$delegate", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/widget/LinearLayout;", "getContainer", "()Landroid/widget/LinearLayout;", "container$delegate", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DevOptsLineChartMini extends Fragment {
    public static final int $stable = 8;

    /* renamed from: chartViewPastPerformances$delegate, reason: from kotlin metadata */
    private final Lazy chartViewPastPerformances = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsLineChartMini$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            PastPerformanceChart chartViewPastPerformances_delegate$lambda$0;
            chartViewPastPerformances_delegate$lambda$0 = DevOptsLineChartMini.chartViewPastPerformances_delegate$lambda$0(DevOptsLineChartMini.this);
            return chartViewPastPerformances_delegate$lambda$0;
        }
    });

    /* renamed from: chartViewExpectedPerformances$delegate, reason: from kotlin metadata */
    private final Lazy chartViewExpectedPerformances = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsLineChartMini$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ExpectedPerformanceChart chartViewExpectedPerformances_delegate$lambda$1;
            chartViewExpectedPerformances_delegate$lambda$1 = DevOptsLineChartMini.chartViewExpectedPerformances_delegate$lambda$1(DevOptsLineChartMini.this);
            return chartViewExpectedPerformances_delegate$lambda$1;
        }
    });

    /* renamed from: container$delegate, reason: from kotlin metadata */
    private final Lazy container = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsLineChartMini$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            LinearLayout container_delegate$lambda$2;
            container_delegate$lambda$2 = DevOptsLineChartMini.container_delegate$lambda$2(DevOptsLineChartMini.this);
            return container_delegate$lambda$2;
        }
    });

    private final PastPerformanceChart getChartViewPastPerformances() {
        return (PastPerformanceChart) this.chartViewPastPerformances.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PastPerformanceChart chartViewPastPerformances_delegate$lambda$0(DevOptsLineChartMini devOptsLineChartMini) {
        Context requireContext = devOptsLineChartMini.requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        return new PastPerformanceChart(requireContext, null, 0, 6, null);
    }

    private final ExpectedPerformanceChart getChartViewExpectedPerformances() {
        return (ExpectedPerformanceChart) this.chartViewExpectedPerformances.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExpectedPerformanceChart chartViewExpectedPerformances_delegate$lambda$1(DevOptsLineChartMini devOptsLineChartMini) {
        Context requireContext = devOptsLineChartMini.requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        return new ExpectedPerformanceChart(requireContext, null, 0, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LinearLayout container_delegate$lambda$2(DevOptsLineChartMini devOptsLineChartMini) {
        return new LinearLayout(devOptsLineChartMini.requireContext());
    }

    private final LinearLayout getContainer() {
        return (LinearLayout) this.container.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LinearLayout container2 = getContainer();
        container2.setLayoutParams(new ViewGroup.LayoutParams(Resources.getSystem().getDisplayMetrics().widthPixels / 2, -2));
        container2.setOrientation(1);
        container2.setPadding(16, 16, 16, 16);
        TextView textView = new TextView(requireContext());
        textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        textView.setText("Past performance mini chart");
        DSExtensionsKt.setTextStyle(textView, Integer.valueOf(R.style.Label2));
        container2.addView(textView);
        container2.addView(getChartViewPastPerformances());
        View view = new View(requireContext());
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, 50));
        container2.addView(view);
        TextView textView2 = new TextView(requireContext());
        textView2.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        textView2.setText("Expected performance mini chart");
        DSExtensionsKt.setTextStyle(textView2, Integer.valueOf(R.style.Label2));
        container2.addView(textView2);
        container2.addView(getChartViewExpectedPerformances());
        return DeveloperOptionsActivity.INSTANCE.setupView(this, DeveloperOptionsActivity.Mode.LineChartMini, inflater, container, getContainer());
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = new IntRange(1, 10).iterator();
        while (it.hasNext()) {
            int nextInt = ((IntIterator) it).nextInt();
            int nextInt2 = Random.INSTANCE.nextInt(nextInt * 10, nextInt * 15);
            Iterator<Integer> it2 = new IntRange(1, 12).iterator();
            while (it2.hasNext()) {
                int nextInt3 = ((IntIterator) it2).nextInt();
                arrayList.add(new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse((nextInt + YearClass.CLASS_2011) + InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER + nextInt3 + "-01"), Float.valueOf(Random.INSTANCE.nextInt(nextInt2, nextInt2 + 5 + nextInt3))));
            }
        }
        getChartViewPastPerformances().setup(5.0f, 200.0f, arrayList);
        Calendar calendar = Calendar.getInstance();
        Date parse = new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2022-01-01");
        Intrinsics.checkNotNull(parse);
        calendar.setTime(parse);
        int i = calendar.get(1);
        Calendar calendar2 = Calendar.getInstance();
        Date parse2 = new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2032-01-01");
        Intrinsics.checkNotNull(parse2);
        calendar2.setTime(parse2);
        int i2 = calendar2.get(1);
        ExpectedPerformanceChart chartViewExpectedPerformances = getChartViewExpectedPerformances();
        int i3 = R.color.SpacePrimaryRegular;
        List listOf = CollectionsKt.listOf((Object[]) new LineChartMini.PerformanceHistory[]{new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2022-01-01"), Float.valueOf(5000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2023-01-01"), Float.valueOf(11373.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2024-01-01"), Float.valueOf(18000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2025-01-01"), Float.valueOf(25000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2026-01-01"), Float.valueOf(32300.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2027-01-01"), Float.valueOf(40000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2028-01-01"), Float.valueOf(48000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2029-01-01"), Float.valueOf(56000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2030-01-01"), Float.valueOf(65000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2031-01-01"), Float.valueOf(74000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2032-01-01"), Float.valueOf(84000.0f))});
        List listOf2 = CollectionsKt.listOf((Object[]) new LineChartMini.PerformanceHistory[]{new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2022-01-01"), Float.valueOf(5000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2023-01-01"), Float.valueOf(10400.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2024-01-01"), Float.valueOf(16200.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2025-01-01"), Float.valueOf(22500.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2026-01-01"), Float.valueOf(28000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2027-01-01"), Float.valueOf(35000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2028-01-01"), Float.valueOf(42000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2029-01-01"), Float.valueOf(49000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2030-01-01"), Float.valueOf(56000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2031-01-01"), Float.valueOf(63500.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2032-01-01"), Float.valueOf(71000.0f))});
        chartViewExpectedPerformances.setup(i, i2, 4500.0f, 100000.0f, new ExpectedPerformanceChart.PerformanceInfo(listOf, CollectionsKt.listOf((Object[]) new LineChartMini.PerformanceHistory[]{new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2022-01-01"), Float.valueOf(5000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2023-01-01"), Float.valueOf(12400.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2024-01-01"), Float.valueOf(20000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2025-01-01"), Float.valueOf(28000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2026-01-01"), Float.valueOf(36000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2027-01-01"), Float.valueOf(45000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2028-01-01"), Float.valueOf(54200.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2029-01-01"), Float.valueOf(63700.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2030-01-01"), Float.valueOf(74540.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2031-01-01"), Float.valueOf(85600.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2032-01-01"), Float.valueOf(96800.0f))}), CollectionsKt.listOf((Object[]) new LineChartMini.PerformanceHistory[]{new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2022-01-01"), Float.valueOf(5000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2023-01-01"), Float.valueOf(11700.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2024-01-01"), Float.valueOf(18500.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2025-01-01"), Float.valueOf(25800.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2026-01-01"), Float.valueOf(33300.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2027-01-01"), Float.valueOf(42000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2028-01-01"), Float.valueOf(50000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2029-01-01"), Float.valueOf(58000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2030-01-01"), Float.valueOf(67000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2031-01-01"), Float.valueOf(77000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2032-01-01"), Float.valueOf(86500.0f))}), CollectionsKt.listOf((Object[]) new LineChartMini.PerformanceHistory[]{new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2022-01-01"), Float.valueOf(5000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2023-01-01"), Float.valueOf(11000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2024-01-01"), Float.valueOf(17500.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2025-01-01"), Float.valueOf(24000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2026-01-01"), Float.valueOf(31000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2027-01-01"), Float.valueOf(38000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2028-01-01"), Float.valueOf(46000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2029-01-01"), Float.valueOf(53700.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2030-01-01"), Float.valueOf(62000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2031-01-01"), Float.valueOf(70000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2032-01-01"), Float.valueOf(79000.0f))}), listOf2, CollectionsKt.listOf((Object[]) new LineChartMini.PerformanceHistory[]{new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2022-01-01"), Float.valueOf(5000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2023-01-01"), Float.valueOf(11000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2024-01-01"), Float.valueOf(17000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2025-01-01"), Float.valueOf(23000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2026-01-01"), Float.valueOf(29000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2027-01-01"), Float.valueOf(35000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2028-01-01"), Float.valueOf(41000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2029-01-01"), Float.valueOf(47000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2030-01-01"), Float.valueOf(53000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2031-01-01"), Float.valueOf(59000.0f)), new LineChartMini.PerformanceHistory(new SimpleDateFormat(Input.DatePickerInput.DEFAULT_DATE_FORMAT, Locale.UK).parse("2032-01-01"), Float.valueOf(65000.0f))})), i3);
    }
}
