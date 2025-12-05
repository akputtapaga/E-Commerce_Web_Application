import { ComponentFixture, TestBed } from '@angular/core/testing';

import { MasterDisplayComponent } from './master-display.component';

describe('MasterDisplayComponent', () => {
  let component: MasterDisplayComponent;
  let fixture: ComponentFixture<MasterDisplayComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [MasterDisplayComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(MasterDisplayComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
